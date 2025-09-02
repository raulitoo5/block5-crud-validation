package com.example.block5_crud_validation.Application.Teacher.TeacherService;

import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import com.example.block5_crud_validation.Infraestructure.Student.Jpa.StudentRepositoryJpa;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.Teacher.TeacherJpa;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Application.Teacher.Mapper.TeacherMapper;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.PersonRepositoryJpa;
import com.example.block5_crud_validation.Application.Student.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.TeacherRepositoryJpa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService{

    @Autowired
    private TeacherRepositoryJpa teacherRepository;

    @Autowired
    private PersonRepositoryJpa personRepositoryJpa;

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    @Lazy
    private StudentServiceImpl studentService;
    @Autowired
    private StudentRepositoryJpa studentRepository;


    @Override
    public Boolean save(CreateTeacherDto createTeacherDto){
        // First we check if the person exist
        if(!personRepositoryJpa.existsById(createTeacherDto.getPerson_id()))
            return false;

        boolean existStudentWithPerson = studentService.isAnyStudentAssociatedWithPersonId(createTeacherDto.getPerson_id());
        boolean existTeacherWithPerson = isAnyPersonAssociateWithId(createTeacherDto.getPerson_id());
        // We cannot create the teacher if a student exist with this person_id
        if(existStudentWithPerson){
            throw new EntityNotFoundException("Teacher cannot be created because a student is already associated to this person ID");
        }

        if(existTeacherWithPerson){
            throw new EntityNotFoundException("Teacher cannot be created because a teacher is already associated to this person ID");
        }

        teacherRepository.save(teacherMapper.toEntity(createTeacherDto));
        return true;
    }

    @Override
    public UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto){
        Optional<TeacherJpa> teacher = teacherRepository.findById(updateTeacherDto.getId());

        if(updateTeacherDto.getId().equals(null)){
            throw  new EntityNotFoundException("Id it´s not valid");
        }

        if(!personRepositoryJpa.existsById(updateTeacherDto.getPerson_id()))
            throw  new EntityNotFoundException("Person id is not valid");

        teacher.get().setBranch(updateTeacherDto.getBranch());
        teacher.get().setComments(updateTeacherDto.getComments());

        // This is to avoid this error:
        // "trace": "java.lang.NullPointerException: Cannot invoke \"com.example.block5_crud_validation.Entity.Person.setId(java.lang.Integer)\" " +
        // "because the return value of \"com.example.block5_crud_validation.Entity.Teacher.getPerson()\" is null
        if(teacher.get().getPersonJpa() == null){
            PersonJpa personJpa = personRepositoryJpa.findById(updateTeacherDto.getPerson_id())
                    .orElseThrow(() -> new EntityNotFoundException("Person id is not valid"));

            teacher.get().setPersonJpa(personJpa);
        }else{
            if (!Objects.equals(teacher.get().getPersonJpa().getId(), updateTeacherDto.getPerson_id())) {
                if (isAnyPersonAssociateWithId(updateTeacherDto.getPerson_id()))
                    throw new AssignedConstraintViolationException("Teacher cannot be updated because the given person_id is already associated with another teacher");

                if (studentService.isAnyStudentAssociatedWithPersonId(updateTeacherDto.getPerson_id())) {
                    throw new AssignedConstraintViolationException("Teacher cannot be updated because the given person_id is already associated with a student");
                }

                PersonJpa nuevaPersonJpa = personRepositoryJpa.findById(updateTeacherDto.getPerson_id())
                        .orElseThrow(() -> new EntityNotFoundException("Person not found"));
                teacher.get().setPersonJpa(nuevaPersonJpa);
            }
        }

        return teacherMapper.TeacherToUpdateTeacherDto(teacherRepository.save(teacher.get()));
    }

    // CHECKED. It works correctly
    @Override
    public Boolean delete(int id) {
        // Check if the teacher exists
        Optional<TeacherJpa> teacherOptional = teacherRepository.findById(id);
        if (teacherOptional.isEmpty()) {
            throw new EntityNotFoundException("Teacher is not found");
        }

        TeacherJpa teacherJpa = teacherOptional.get();
        PersonJpa personJpa = teacherJpa.getPersonJpa();

        if(personJpa != null){
            personJpa.setTeacherJpa(null);
            personRepositoryJpa.save(personJpa);
        }

        // Unassociate the person to avoid foreign key constraint errors
        teacherJpa.setPersonJpa(null);

        if(teacherJpa.getStudentsJpa() != null){
            for(StudentJpa studentJpa : teacherJpa.getStudentsJpa()){
                studentJpa.setTeacherJpa(null);
                studentRepository.save(studentJpa);
            }
            teacherJpa.getStudentsJpa().clear();
        }

        teacherRepository.save(teacherJpa);  // save the change

        // Now delete the teacher
        teacherRepository.deleteById(id);
        return true;
    }

    @Override
    public TeacherOutputDto findTeacherById(int id, String outputType){
        TeacherJpa teacherJpa = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher with this id is not valid"));

        if(outputType.equals("full")) {
            return teacherMapper.TeacherToFullOutputTeacherDto(teacherJpa);
        }
        else
            return teacherMapper.TeacherToSimpleOutputTeacherDto(teacherJpa);
    }

    @Override
    public List<TeacherOutputDto> findAll(){
        List<TeacherJpa> teacherJpas = teacherRepository.findAll();
        List<TeacherOutputDto> teacherList = teacherRepository.findAll().stream().map(teacher -> (TeacherOutputDto) teacherMapper.TeacherToSimpleOutputTeacherDto(teacher)).toList();
        return teacherList;
    }

    /**
     * This method checks if there is at least one teacher associated to a person with {id}
     * @param id
     * @return
     */
    @Override
    public Boolean isAnyPersonAssociateWithId(int id) {
        List<SimpleOutputTeacherDto> teacherOutputDtos = findAll()
                .stream()
                .map(t -> (SimpleOutputTeacherDto) t)
                .toList();

        for(SimpleOutputTeacherDto simpleOutputPersonDto : teacherOutputDtos){
            if(simpleOutputPersonDto.getPerson_id() == id){
                return true;
            }
        }
        return false;
    }



}
