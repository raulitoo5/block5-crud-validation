package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.TeacherMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService{

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private StudentServiceImpl studentService;

    @Override
    public Boolean save(CreateTeacherDto createTeacherDto){
        // First we check if the person exist
        if(!personRepository.existsById(createTeacherDto.getPerson_id()))
            return false;

        boolean existStudentWithPerson = studentService.isAnyPersonAssociateWithId(createTeacherDto.getPerson_id());
        // We cannot create the teacher if a student exist with this person_id
        if(existStudentWithPerson){
            throw new EntityNotFoundException("Teacher cannot be created because a student associate to this person ID already created");
        }

        teacherRepository.save(teacherMapper.toEntity(createTeacherDto));
        return true;
    }

    @Override
    public UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto){
        Teacher teacher = teacherMapper.toEntity(updateTeacherDto);

        if(updateTeacherDto.getId() == null){
            throw  new EntityNotFoundException("Id it´s not valid");
        }

        if(!personRepository.existsById(updateTeacherDto.getPerson_id()))
            throw  new EntityNotFoundException("Person id is not valid");

        return teacherMapper.TeacherToUpdateTeacherDto(teacherRepository.save(teacher));
    }

    @Override
    public Boolean delete(int id){
        if(!teacherRepository.existsById(id))
            return false;

        teacherRepository.deleteById(id);
        return true;
    }

    @Override
    public TeacherOutputDto findTeacherById(int id, String outputType){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Id is not valid"));

        if(outputType == "full")
            return teacherMapper.TeacherToFullOutputTeacherDto(teacher);
        else
            return teacherMapper.TeacherToSimpleOutputTeacherDto(teacher);
    }

    @Override
    public List<TeacherOutputDto> findAll(){
        List<TeacherOutputDto> teacherList = teacherRepository.findAll().stream().map(teacher -> (TeacherOutputDto) teacherMapper.TeacherToSimpleOutputTeacherDto(teacher)).toList();
        return teacherList;
    }

    @Override
    public Boolean isAnyPersonAssociateWithId(int id) {
        List<Teacher> teacherOutputDtos = findAll()
                .stream()
                .map(t -> teacherMapper.toEntity((SimpleOutputTeacherDto) t))
                .toList();

        for(Teacher teacher : teacherOutputDtos){
            if(teacher.getPerson().getId() == id){
                return true;
            }
        }
        return false;
    }


}
