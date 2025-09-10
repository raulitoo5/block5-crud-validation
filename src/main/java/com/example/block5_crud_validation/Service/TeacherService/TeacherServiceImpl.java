package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.DataBaseConnectionException;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.TeacherMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Utils.Constans;
import com.example.block5_crud_validation.Utils.Messages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class TeacherServiceImpl implements TeacherService{

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    @Lazy
    private StudentServiceImpl studentService;
    @Autowired
    private StudentRepository studentRepository;


    @Override
    public Boolean save(CreateTeacherDto createTeacherDto){
        // First we check if the person exist
        if(!personRepository.existsById(createTeacherDto.getPerson_id()))
            return false;

        boolean existStudentWithPerson = studentService.isAnyStudentAssociatedWithPersonId(createTeacherDto.getPerson_id());
        boolean existTeacherWithPerson = isAnyPersonAssociateWithId(createTeacherDto.getPerson_id());
        // We cannot create the teacher if a student exist with this person_id
        if(existStudentWithPerson){
            throw new EntityNotFoundException(Messages.ERROR_TEACHER_NOT_FOUND);
        }

        if(existTeacherWithPerson){
            throw new AssignedConstraintViolationException(Messages.ERROR_TEACHER_ALREADY_ASSOCIATED);
        }

        try {
            teacherRepository.save(teacherMapper.toEntity(createTeacherDto));
        }catch (Exception e){
            throw new DataBaseConnectionException(e.getMessage());
        }
        return true;
    }

    @Override
    public UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto){
        Teacher teacher = teacherRepository.findById(updateTeacherDto.getId())
                .orElseThrow(() -> new EntityNotFoundException(Messages.ERROR_TEACHER_NOT_FOUND));

        if(!personRepository.existsById(updateTeacherDto.getPerson_id()))
            throw  new EntityNotFoundException(String.format(Messages.ERROR_PERSON_BY_ID_NOT_FOUND, updateTeacherDto.getPerson_id()));

        teacher.setBranch(updateTeacherDto.getBranch());
        teacher.setComments(updateTeacherDto.getComments());

        // This is to avoid this error:
        // "trace": "java.lang.NullPointerException: Cannot invoke \"com.example.block5_crud_validation.Entity.Person.setId(java.lang.Integer)\" " +
        // "because the return value of \"com.example.block5_crud_validation.Entity.Teacher.getPerson()\" is null
        if(teacher.getPerson() == null){
            Person person = personRepository.findById(updateTeacherDto.getPerson_id())
                    .orElseThrow(() -> new EntityNotFoundException(Messages.NOT_FOUND_PERSON_CREATING_TEACHER));

            teacher.setPerson(person);
        }else{
            if (!Objects.equals(teacher.getPerson().getId(), updateTeacherDto.getPerson_id())) {
                if (isAnyPersonAssociateWithId(updateTeacherDto.getPerson_id()))
                    throw new AssignedConstraintViolationException(Messages.ERROR_PERSON_ALREADY_ASSOCIATED_WITH_TEACHER);

                if (studentService.isAnyStudentAssociatedWithPersonId(updateTeacherDto.getPerson_id())) {
                    throw new AssignedConstraintViolationException(Messages.ERROR_PERSON_ALREADY_ASSOCIATED_WITH_STUDENT);
                }

                Person nuevaPerson = personRepository.findById(updateTeacherDto.getPerson_id())
                        .orElseThrow(() -> new EntityNotFoundException(Messages.NOT_FOUND_PERSON_CREATING_TEACHER));
                teacher.setPerson(nuevaPerson);
            }
        }

        return teacherMapper.TeacherToUpdateTeacherDto(teacherRepository.save(teacher));
    }

    // CHECKED. It works correctly
    @Override
    public Boolean delete(int id) {
        // Check if the teacher exists

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.ERROR_TEACHER_NOT_FOUND));
        Person person = teacher.getPerson();

        if(person != null){
            person.setTeacher(null);

            try {
                personRepository.save(person);
            }catch (Exception e){
                throw new DataBaseConnectionException(e.getMessage());
            }
        }

        // Unassociate the person to avoid foreign key constraint errors
        teacher.setPerson(null);

        if(teacher.getStudents() != null && !teacher.getStudents().isEmpty()){
            for(Student student : teacher.getStudents()) {
                student.setTeacher(null);
            }
            try {
                studentRepository.saveAll(teacher.getStudents());
            }catch (DataBaseConnectionException e){
                throw new DataBaseConnectionException(e.getMessage());
            }

            teacher.getStudents().clear();
        }

        teacherRepository.save(teacher);  // save the change

        // Now delete the teacher
        try {
            teacherRepository.deleteById(id);
        }catch (DataBaseConnectionException e){
            throw new DataBaseConnectionException(e.getMessage());
        }

        return true;
    }

    @Override
    public TeacherOutputDto findTeacherById(int id, String outputType){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.ERROR_TEACHER_NOT_FOUND));

        return outputType.equals(Constans.OUTPUT_TYPE_FULL)
                ? teacherMapper.TeacherToFullOutputTeacherDto(teacher)
                : teacherMapper.TeacherToSimpleOutputTeacherDto(teacher);
    }

    @Override
    public List<TeacherOutputDto> findAll(){
        List<Teacher> teachers = teacherRepository.findAll();

        if(teachers.isEmpty()){
            throw new EntityNotFoundException(Messages.NOT_FOUND_TEACHERS_IN_FINDALL);
        }

        return teacherRepository.findAll().stream().map(teacher -> (TeacherOutputDto) teacherMapper.TeacherToSimpleOutputTeacherDto(teacher)).toList();
    }


    @Override
    public Boolean isAnyPersonAssociateWithId(int id) {
        return findAll()
                .stream()
                .anyMatch(t -> t.getPerson_id() == id);
    }
}
