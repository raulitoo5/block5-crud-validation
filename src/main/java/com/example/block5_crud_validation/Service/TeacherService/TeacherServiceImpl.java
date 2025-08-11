package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.TeacherMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;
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
        Teacher teacher = teacherMapper.toEntity(updateTeacherDto);

        if(updateTeacherDto.getId().equals(null)){
            throw  new EntityNotFoundException("Id it´s not valid");
        }

        if(!personRepository.existsById(updateTeacherDto.getPerson_id()))
            throw  new EntityNotFoundException("Person id is not valid");

        return teacherMapper.TeacherToUpdateTeacherDto(teacherRepository.save(teacher));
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
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Id is not valid"));

        System.out.println("el tipo es: " +  outputType);

        if(outputType.equals("full")) {
            System.out.println("full");
            return teacherMapper.TeacherToFullOutputTeacherDto(teacher);
        }
        else
            return teacherMapper.TeacherToSimpleOutputTeacherDto(teacher);
    }

    @Override
    public List<TeacherOutputDto> findAll(){
        List<Teacher> teachers = teacherRepository.findAll();
        System.out.println("los teachers dsjfñadsjfa son: " +  teachers);
        List<TeacherOutputDto> teacherList = teacherRepository.findAll().stream().map(teacher -> (TeacherOutputDto) teacherMapper.TeacherToSimpleOutputTeacherDto(teacher)).toList();
        System.out.println("Teacher List es: " + teacherList);
        return teacherList;
    }

    @Override
    public Boolean isAnyPersonAssociateWithId(int id) {
        List<SimpleOutputTeacherDto> teacherOutputDtos = findAll()
                .stream()
                .map(t -> (SimpleOutputTeacherDto) t)
                .toList();

        teacherOutputDtos.forEach(System.out::println);

        for(SimpleOutputTeacherDto simpleOutputPersonDto : teacherOutputDtos){
            if(simpleOutputPersonDto.getPerson_id() == id){
                return true;
            }
        }
        return false;
    }



}
