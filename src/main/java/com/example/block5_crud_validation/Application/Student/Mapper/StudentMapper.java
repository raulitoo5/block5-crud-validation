package com.example.block5_crud_validation.Application.Student.Mapper;

import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.Input.CreateStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut.FullOutPutStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut.SimpleOutPutStudentDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel="spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface StudentMapper {

    StudentJpa toEntity (CreateStudentDto createStudentDto);
    StudentJpa toEntity (UpdateStudentDto updateStudentDto);
    StudentJpa toEntity (FullOutPutStudentDto fullOutPutStudentDto);

    @Mapping(target = "personJpa.id", source = "person_id")
    @Mapping(target = "teacherJpa.id", source = "teacher_id")
    StudentJpa toEntity (SimpleOutPutStudentDto simpleOutPutStudentDto);

    @Mapping(target = "person_id", source = "personJpa.id")
    @Mapping(target = "teacher_id", source = "teacherJpa.id")
    CreateStudentDto StudentToCreateStudentDto ( StudentJpa studentJpa);

    @Mapping(target = "person_id", source = "personJpa.id")
    @Mapping(target = "teacher_id", source = "teacherJpa.id")
    UpdateStudentDto StudentToUpdateStudentDto ( StudentJpa studentJpa);

    @Mapping(target="personDTO", source = "personJpa")
    @Mapping(target="teacherDto", source = "teacherJpa")
    @Mapping(target="subjectsDtos", source = "subjectsJpa")
    FullOutPutStudentDto StudentToFullOutputStudentDto (StudentJpa studentJpa);

    @Mapping(target = "person_id", source = "personJpa.id")
    @Mapping(target = "teacher_id", source = "teacherJpa.id")
    SimpleOutPutStudentDto StudentToSimpleOutputStudentDto (StudentJpa studentJpa);
}
