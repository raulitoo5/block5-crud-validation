package com.example.block5_crud_validation.Application.Teacher.TeacherService;

import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.TeacherOutputDto;

import java.util.List;

public interface TeacherService {
    Boolean save(CreateTeacherDto createTeacherDto);
    UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto);
    Boolean delete(int id);
    TeacherOutputDto findTeacherById(int id, String outputType);
    List<TeacherOutputDto> findAll();
    Boolean isAnyPersonAssociateWithId (int id);
}
