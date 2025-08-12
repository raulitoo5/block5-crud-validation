package com.example.block5_crud_validation.Mapper;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.FullOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Entity.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubjectMapper {

    Subject toEntity (CreateSubjectDto createSubjectDto);
    Subject toEntity (UpdateSubjectDto updateSubjectDto);

    @Mapping(target="students", source = "studentsDto")
    Subject toEntity (FullOutputSubjectDto fullOutPutSubjectDto);

    Subject toEntity (SimpleOutputSubjectDto simpleOutPutSubjectDto);
    Subject toEntity (SubjectOutputDto subjectOutputDto);

    CreateSubjectDto SubjectToCreateSubjectDto ( Subject subject);
    UpdateSubjectDto SubjectToUpdateSubjectDto ( Subject subject);

    @Mapping(target="subject", source="subject")
    @Mapping(target="comments", source="comments")
    @Mapping(target="initialDate", source="initialDate")
    @Mapping(target="finishDate", source="finishDate")
    @Mapping(target="studentsDto", source="students")
    FullOutputSubjectDto SubjectToFullOutputSubjectDto (Subject subject);

    @Mapping(target="subject", source="subject")
    @Mapping(target="comments", source="comments")
    @Mapping(target="initialDate", source="initialDate")
    @Mapping(target="finishDate", source="finishDate")
    SimpleOutputSubjectDto SubjectToSimpleOutputSubjectDto (Subject subject);

    SubjectOutputDto SubjectToSubjectOutputDto (Subject subject);

}
