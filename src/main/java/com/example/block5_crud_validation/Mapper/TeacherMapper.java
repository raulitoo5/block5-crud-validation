package com.example.block5_crud_validation.Mapper;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.FullOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {StudentMapper.class})
public interface TeacherMapper {

    @Mapping(target = "person.id", source = "person_id")
    Teacher toEntity (CreateTeacherDto createTeacherDto);

    @Mapping(target = "person.id", source = "person_id")
    Teacher toEntity (UpdateTeacherDto updateTeacherDto);
    Teacher toEntity (FullOutputTeacherDto fullOutPutTeacherDto);
    Teacher toEntity (SimpleOutputTeacherDto simpleOutPutTeacherDto);

    @Mapping(target = "person_id", source = "person.id")
    CreateTeacherDto TeacherToCreateTeacherDto ( Teacher teacher);

    @Mapping(target = "person_id", source = "person.id")
    UpdateTeacherDto TeacherToUpdateTeacherDto ( Teacher teacher);

    @Mapping(target = "person_id", source = "person.id")
    @Mapping(target = "studentsDtos", source = "students")
    FullOutputTeacherDto TeacherToFullOutputTeacherDto (Teacher teacher);

    @Mapping(target = "person_id", source = "person.id")
    SimpleOutputTeacherDto TeacherToSimpleOutputTeacherDto (Teacher teacher);
}
