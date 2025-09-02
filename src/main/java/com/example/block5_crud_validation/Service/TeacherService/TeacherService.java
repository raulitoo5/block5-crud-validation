package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;

import java.util.List;

public interface TeacherService {
    Boolean save(CreateTeacherDto createTeacherDto);
    UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto);
    Boolean delete(int id);
    TeacherOutputDto findTeacherById(int id, String outputType);
    List<TeacherOutputDto> findAll();
    Boolean isAnyPersonAssociateWithId (int id);
}
