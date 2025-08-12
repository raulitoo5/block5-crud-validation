package com.example.block5_crud_validation.Service.StudentService;

import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Subject;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Mapper.StudentMapper;
import com.example.block5_crud_validation.Mapper.TeacherMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.SubjectRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import com.example.block5_crud_validation.Service.TeacherService.TeacherServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private PersonMapper personMapper;
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private TeacherServiceImpl teacherService;
    @Autowired
    private TeacherMapper teacherMapper;
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public Boolean save(CreateStudentDto createStudentDto) {
        // We need to retrieve the associated Person. Now we have the person_id, and we should
        // use the method to get this person and check that it is a valid one.

        Student student = studentMapper.toEntity(createStudentDto);

        // First, we have to check if the person exists. If it doesn’t exist, we cannot create the student.
        Optional<Person> optionalPerson = personRepository.findById(createStudentDto.getPerson_id());

        if(optionalPerson.isEmpty())
            throw new EntityNotFoundException("The student cannot be created because there isn´t any person with this id");
        else
            student.setPerson(optionalPerson.get());

        // We have to check if a teacher is associated with this person_id.
        // If one exists, we cannot create the student because a constraint is that a
        // person cannot be both a teacher and a student at the same time.
        boolean existStudentWithPerson = isAnyStudentAssociatedWithPersonId(createStudentDto.getPerson_id());
        boolean existTeacherWithPerson = teacherService.isAnyPersonAssociateWithId(createStudentDto.getPerson_id());
        // We cannot create the teacher if a student exist with this person_id
        if(existStudentWithPerson){
            throw new EntityNotFoundException("Teacher cannot be created because a student is already associated to this person ID");
        }

        if(existTeacherWithPerson){
            throw new EntityNotFoundException("Teacher cannot be created because a teacher is already associated to this person ID");
        }

        // We check if there is any teacher with this ID.
        Optional<Teacher> teacherOptional = teacherRepository.findById(createStudentDto.getTeacher_id());
        if(teacherOptional.isEmpty()){
            throw new EntityNotFoundException("The student cannot be created because the teacher id is not associated to any teacher");
        }

        student.setTeacher(teacherOptional.get());

        studentRepository.save(student);
        return true;
    }

    @Override
    public UpdateStudentDto updateStudent(UpdateStudentDto updateStudentDto) {

        Student student = studentMapper.toEntity(updateStudentDto);

        if(updateStudentDto.getId() != null) {
            // First we have to check it student exists
            studentRepository.findById(updateStudentDto.getId()).
                    orElseThrow(() -> new EntityNotFoundException("Student with id " + updateStudentDto.getId() + "not found"));
        }

        if((Integer) updateStudentDto.getPerson_id() != null) {
            // Check if person id is associate to a person
            Person person = personRepository.findById(updateStudentDto.getPerson_id())
                    .orElseThrow(() -> new EntityNotFoundException("Person with id " + updateStudentDto.getPerson_id() + "not found"));

            student.setPerson(person);
        }

        if((Integer) updateStudentDto.getTeacher_id() != null) {
            Teacher teacher = teacherRepository.findById(updateStudentDto.getTeacher_id())
                    .orElseThrow(() -> new EntityNotFoundException("Teacher with id " + updateStudentDto.getTeacher_id() + "not found"));
            if(teacher == null)
                throw new EntityNotFoundException("Teacher with id " + updateStudentDto.getTeacher_id() + " not found");

            student.setTeacher(teacher);

        }

        return studentMapper.StudentToUpdateStudentDto(studentRepository.save(student));
    }

    // CHECKED. It works correctly
    @Override
    public Boolean delete(int id) {
        Optional<Student> student = studentRepository.findById(id);

        if(student.isEmpty()){
        // If no student exists with this ID, it is not possible to delete.
            throw new EntityNotFoundException("Student not found");
        }

        Teacher teacher = student.get().getTeacher();
        if(teacher != null){
            student.get().setTeacher(null);
            teacher.getStudents().remove(student);
            teacherRepository.save(teacher);
        }

        Person person = student.get().getPerson();
        if(person != null){
            student.get().setPerson(null);
            person.setStudent(null);
            personRepository.save(person);
        }

        List<Subject> subjects = student.get().getSubjects();
        if(subjects != null){
            student.get().setSubjects(null);
            subjects.forEach(s -> {
                s.getStudents().remove(student.get());
            });

            subjectRepository.saveAll(subjects);
        }

        studentRepository.save(student.get());
        studentRepository.deleteById(id);
        return true;
    }

    @Override
    public StudentOutputDto findStudentById(int id, String outputType) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " not found"));

        if(outputType.equals("simple")) {
            return studentMapper.StudentToSimpleOutputStudentDto(student);
        }
        else if (outputType.equals("full"))
            return studentMapper.StudentToFullOutputStudentDto(student);

        return null;
    }

    @Override
    public List<StudentOutputDto> findAll(){
        List<Student> listStudent = studentRepository.findAll();

        return listStudent
                    .stream()
                    .map(student -> (StudentOutputDto) studentMapper.StudentToSimpleOutputStudentDto(student))
                    .toList();
    }

    /**
     * This method checks if there is a student associated with a person using this ID.
     * It is used in the save method of Teacher because if we try to create a teacher associated
     * with a person (e.g., with ID 5) and a student is already associated with that person,
     * the teacher will not be created.
     *
     * @param id
     * @return
     */
    @Override
    public Boolean isAnyStudentAssociatedWithPersonId(int id){
        List<Student> StudentList = findAll()
                .stream()
                .map(studentOutputDto -> studentMapper.toEntity((SimpleOutPutStudentDto) studentOutputDto))
                .toList();

        List<StudentOutputDto> studentlIst2 = findAll();

        return StudentList
                .stream()
                .anyMatch(student -> student.getPerson().getId() == id);

//        // We can also do it with a normal for
//        for(Student student : StudentList){
//            if(student.getPerson().getId() == id){
//                return true;
//            }
//        }
//        return false;

    }

}
