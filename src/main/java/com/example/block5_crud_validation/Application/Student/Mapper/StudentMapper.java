package com.example.block5_crud_validation.Application.Student.Mapper;

import com.example.block5_crud_validation.Domain.Student.Student;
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

    @Mapping(target = "person.id", source = "person_id")
    @Mapping(target = "teacher.id", source = "teacher_id")
    Student toEntity (SimpleOutPutStudentDto simpleOutPutStudentDto);

    @Mapping(target = "person_id", source = "person.id")
    @Mapping(target = "teacher_id", source = "teacher.id")
    CreateStudentDto StudentToCreateStudentDto ( Student student);

    @Mapping(target = "person_id", source = "person.id")
    @Mapping(target = "teacher_id", source = "teacher.id")
    UpdateStudentDto StudentToUpdateStudentDto ( Student student);

    @Mapping(target="personDTO", source = "person")
    @Mapping(target="teacherDto", source = "teacher")
    @Mapping(target="subjectsDtos", source = "subjects")
    FullOutPutStudentDto StudentToFullOutputStudentDto (Student student);

    @Mapping(target = "person_id", source = "person.id")
    @Mapping(target = "teacher_id", source = "teacher.id")
    SimpleOutPutStudentDto StudentToSimpleOutputStudentDto (Student student);
}
