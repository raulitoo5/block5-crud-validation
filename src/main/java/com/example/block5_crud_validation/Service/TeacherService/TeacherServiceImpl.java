package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.TeacherMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeacherServiceImpl {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private TeacherMapper teacherMapper;


    Boolean save(CreateTeacherDto createTeacherDto){
        // First we check if the person exist
        if(!personRepository.existsById(createTeacherDto.getPerson_id()))
            return false;

        teacherRepository.save(teacherMapper.toEntity(createTeacherDto));
        return true;
    }

    UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto){
        Teacher teacher = teacherMapper.toEntity(updateTeacherDto);

        if(updateTeacherDto.getId() == null){
            throw  new EntityNotFoundException("Id it´s not valid");
        }

        if(!personRepository.existsById(updateTeacherDto.getPerson_id()))
            throw  new EntityNotFoundException("Person id is not valid");

        return teacherMapper.TeacherToUpdateTeacherDto(teacherRepository.save(teacher));
    }

    Boolean delete(int id){
        if(!teacherRepository.existsById(id))
            return false;

        teacherRepository.deleteById(id);
        return true;
    }

    TeacherOutputDto findTeacherById(int id, String type){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Id is not valid"));

        if(type == "full")
            return teacherMapper.TeacherToFullOutputTeacherDto(teacher);
        else
            return teacherMapper.TeacherToSimpleOutputTeacherDto(teacher);
    }





}
