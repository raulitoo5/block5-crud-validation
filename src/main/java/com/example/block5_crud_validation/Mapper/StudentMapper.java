package com.example.block5_crud_validation.Mapper;

import ch.qos.logback.core.model.ComponentModel;
import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.FullOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel="spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface StudentMapper {

    Student toEntity (CreateStudentDto createStudentDto);
    Student toEntity (UpdateStudentDto updateStudentDto);
    Student toEntity (FullOutPutStudentDto fullOutPutStudentDto);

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
