package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.TeacherMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import com.sun.tools.jconsole.JConsoleContext;
import com.sun.tools.jconsole.JConsolePlugin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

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
        Optional<Teacher> teacher = teacherRepository.findById(updateTeacherDto.getId());

        if(updateTeacherDto.getId().equals(null)){
            throw  new EntityNotFoundException("Id it´s not valid");
        }

        if(!personRepository.existsById(updateTeacherDto.getPerson_id()))
            throw  new EntityNotFoundException("Person id is not valid");

        teacher.get().setBranch(updateTeacherDto.getBranch());
        teacher.get().setComments(updateTeacherDto.getComments());

        // This is to avoid this error:
        // "trace": "java.lang.NullPointerException: Cannot invoke \"com.example.block5_crud_validation.Entity.Person.setId(java.lang.Integer)\" " +
        // "because the return value of \"com.example.block5_crud_validation.Entity.Teacher.getPerson()\" is null
        if(teacher.get().getPerson() == null){
            Person person = personRepository.findById(updateTeacherDto.getPerson_id())
                    .orElseThrow(() -> new EntityNotFoundException("Person id is not valid"));

            teacher.get().setPerson(person);
        }else{
            if (!Objects.equals(teacher.get().getPerson().getId(), updateTeacherDto.getPerson_id())) {
                if (isAnyPersonAssociateWithId(updateTeacherDto.getPerson_id()))
                    throw new AssignedConstraintViolationException("Teacher cannot be updated because the given person_id is already associated with another teacher");

                if (studentService.isAnyStudentAssociatedWithPersonId(updateTeacherDto.getPerson_id())) {
                    throw new AssignedConstraintViolationException("Teacher cannot be updated because the given person_id is already associated with a student");
                }

                Person nuevaPerson = personRepository.findById(updateTeacherDto.getPerson_id())
                        .orElseThrow(() -> new EntityNotFoundException("Person not found"));
                teacher.get().setPerson(nuevaPerson);
                System.out.println("El teacher después de setPerson es: " + teacher.get() );
            }
        }

        System.out.println("El teacher es: " + teacher.get());
        return teacherMapper.TeacherToUpdateTeacherDto(teacherRepository.save(teacher.get()));
    }

    // CHECKED. It works correctly
    @Override
    public Boolean delete(int id) {
        // Check if the teacher exists
        Optional<Teacher> teacherOptional = teacherRepository.findById(id);
        if (teacherOptional.isEmpty()) {
            throw new EntityNotFoundException("Teacher is not found");
        }

        Teacher teacher = teacherOptional.get();
        Person person = teacher.getPerson();

        if(person != null){
            person.setTeacher(null);
            personRepository.save(person);
        }

        // Unassociate the person to avoid foreign key constraint errors
        teacher.setPerson(null);

        if(teacher.getStudents() != null){
            for(Student student : teacher.getStudents()){
                student.setTeacher(null);
                studentRepository.save(student);
            }
            teacher.getStudents().clear();
        }

        teacherRepository.save(teacher);  // save the change

        // Now delete the teacher
        teacherRepository.deleteById(id);
        return true;
    }

    @Override
    public TeacherOutputDto findTeacherById(int id, String outputType){
        System.out.println("el id es: " + id + outputType);
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher with this id is not valid"));

        if(outputType.equals("full")) {
            return teacherMapper.TeacherToFullOutputTeacherDto(teacher);
        }
        else
            return teacherMapper.TeacherToSimpleOutputTeacherDto(teacher);
    }

    @Override
    public List<TeacherOutputDto> findAll(){
        List<Teacher> teachers = teacherRepository.findAll();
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
