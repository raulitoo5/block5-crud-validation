package com.example.block5_crud_validation.Service.StudentService;

import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Subject;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.Exceptions.DataBaseConnectionException;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.StudentMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.SubjectRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import com.example.block5_crud_validation.Service.TeacherService.TeacherServiceImpl;
import com.example.block5_crud_validation.Utils.Constans;
import com.example.block5_crud_validation.Utils.Messages;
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
    private PersonRepository personRepository;
    @Autowired
    private TeacherServiceImpl teacherService;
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
        Person optionalPerson = personRepository.findById(createStudentDto.getPerson_id())
                .orElseThrow(() -> new EntityNotFoundException(Messages.ERROR_PERSON_NOT_FOUND_CREATING_STUDENT));

        student.setPerson(optionalPerson);

        // We have to check if a teacher is associated with this person_id.
        // If one exists, we cannot create the student because a constraint is that a
        // person cannot be both a teacher and a student at the same time.
        boolean existStudentWithPerson = isAnyStudentAssociatedWithPersonId(createStudentDto.getPerson_id());
        boolean existTeacherWithPerson = teacherService.isAnyPersonAssociateWithId(createStudentDto.getPerson_id());
        // We cannot create the teacher if a student exist with this person_id
        if(existStudentWithPerson){
            throw new EntityNotFoundException(Messages.ERROR_STUDENT_ALREADY_ASSOCIATED);
        }

        if(existTeacherWithPerson){
            throw new EntityNotFoundException(Messages.ERROR_TEACHER_ALREADY_ASSOCIATED);
        }

        // We check if there is any teacher with this ID.
        Optional<Teacher> teacherOptional = teacherRepository.findById(createStudentDto.getTeacher_id());
        if(teacherOptional.isEmpty()){
            throw new EntityNotFoundException(Messages.ERROR_TEACHER_NOT_FOUND);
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
                    orElseThrow(() -> new EntityNotFoundException(String.format(Messages.ERROR_STUDENT_BY_ID_NOT_FOUND, updateStudentDto.getId())));
        }

        // Check if person id is associate to a person
        Person person = personRepository.findById(updateStudentDto.getPerson_id())
                .orElseThrow(() -> new EntityNotFoundException(String.format(Messages.ERROR_PERSON_BY_ID_NOT_FOUND, updateStudentDto.getPerson_id())));
        student.setPerson(person);

        Teacher teacher = teacherRepository.findById(updateStudentDto.getTeacher_id())
                .orElseThrow(() -> new EntityNotFoundException(String.format(Messages.ERROR_TEACHER_BY_ID_NOT_FOUND, updateStudentDto.getTeacher_id())));

        student.setTeacher(teacher);

        return studentMapper.StudentToUpdateStudentDto(studentRepository.save(student));
    }

    // CHECKED. It works correctly
    @Override
    public Boolean delete(int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.ERROR_STUDENT_BY_ID_NOT_FOUND));

        try {
            Teacher teacher = student.getTeacher();
            if (teacher != null) {
                student.setTeacher(null);
                teacher.getStudents().remove(student);
                teacherRepository.save(teacher);
            }
        }catch (DataBaseConnectionException ex){
            throw new DataBaseConnectionException(ex.getMessage());
        }

        try {
            Person person = student.getPerson();
            if (person != null) {
                student.setPerson(null);
                person.setStudent(null);
                personRepository.save(person);
            }
        }catch (DataBaseConnectionException ex){
            throw new DataBaseConnectionException(ex.getMessage());
        }

        try {
            List<Subject> subjects = student.getSubjects();
            if (subjects != null) {
                student.setSubjects(null);
                subjects.forEach(s -> {
                    s.getStudents().remove(student);
                });

                subjectRepository.saveAll(subjects);
            }

            studentRepository.save(student);
            studentRepository.deleteById(id);

        }catch (DataBaseConnectionException ex){
            throw new DataBaseConnectionException(ex.getMessage());
        }
        return true;
    }

    @Override
    public StudentOutputDto findStudentById(int id, String outputType) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format(Messages.ERROR_STUDENT_BY_ID_NOT_FOUND, id)));

        if(outputType.equals(Constans.OUTPUT_TYPE_SIMPLE))
            return studentMapper.StudentToSimpleOutputStudentDto(student);
        else if (outputType.equals(Constans.OUTPUT_TYPE_FULL))
            return studentMapper.StudentToFullOutputStudentDto(student);

        return null;
    }

    @Override
    public List<StudentOutputDto> findAll(){

        List<Student> listStudent;
        try {
            listStudent = studentRepository.findAll();
        }catch (DataBaseConnectionException ex){
            throw new DataBaseConnectionException(ex.getMessage());
        }

        if(listStudent.isEmpty()){
            throw new  EntityNotFoundException(Messages.NOT_FOUND_STUDENTS_IN_FINDALL);
        }

        return listStudent
                    .stream()
                    .map(student -> (StudentOutputDto) studentMapper.StudentToSimpleOutputStudentDto(student))
                    .toList();
    }

    @Override
    public Boolean isAnyStudentAssociatedWithPersonId(int id){
        List<Student> StudentList = findAll()
                .stream()
                .map(studentOutputDto -> studentMapper.toEntity((SimpleOutPutStudentDto) studentOutputDto))
                .toList();

        return StudentList
                .stream()
                .anyMatch(student -> student.getPerson().getId() == id);
    }

}
