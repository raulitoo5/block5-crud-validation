package com.example.block5_crud_validation.Application.Teacher.Mapper;

import com.example.block5_crud_validation.Application.Student.Mapper.StudentMapper;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.FullOutputTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.Teacher.TeacherJpa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {StudentMapper.class})
public interface TeacherMapper {

    @Mapping(target = "person.id", source = "person_id")
    TeacherJpa toEntity (CreateTeacherDto createTeacherDto);

    @Mapping(target = "person.id", source = "person_id")
    TeacherJpa toEntity (UpdateTeacherDto updateTeacherDto);
    TeacherJpa toEntity (FullOutputTeacherDto fullOutPutTeacherDto);
    TeacherJpa toEntity (SimpleOutputTeacherDto simpleOutPutTeacherDto);

    @Mapping(target = "person_id", source = "person.id")
    CreateTeacherDto TeacherToCreateTeacherDto ( TeacherJpa teacherJpa);

    @Mapping(target = "person_id", source = "person.id")
    UpdateTeacherDto TeacherToUpdateTeacherDto ( TeacherJpa teacherJpa);

    @Mapping(target = "person_id", source = "person.id")
    @Mapping(target = "studentsDtos", source = "students")
    FullOutputTeacherDto TeacherToFullOutputTeacherDto (TeacherJpa teacherJpa);

    @Mapping(target = "person_id", source = "person.id")
    SimpleOutputTeacherDto TeacherToSimpleOutputTeacherDto (TeacherJpa teacherJpa);
}
