package com.example.block5_crud_validation.Mapper;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.FullOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    Teacher toEntity (CreateTeacherDto createTeacherDto);
    Teacher toEntity (UpdateTeacherDto updateTeacherDto);
    Teacher toEntity (FullOutputTeacherDto fullOutPutTeacherDto);
    Teacher toEntity (SimpleOutputTeacherDto simpleOutPutTeacherDto);

    CreateTeacherDto TeacherToCreateTeacherDto ( Teacher teacher);
    UpdateTeacherDto TeacherToUpdateTeacherDto ( Teacher teacher);
    FullOutputTeacherDto TeacherToFullOutputTeacherDto (Teacher teacher);
    SimpleOutPutStudentDto TeacherToSimpleOutputTeacherDto (Teacher teacher);
}
