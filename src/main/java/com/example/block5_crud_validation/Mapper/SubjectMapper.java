package com.example.block5_crud_validation.Mapper;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.FullOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Entity.Subject;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubjectMapper {
    Subject toEntity (CreateSubjectDto createSubjectDto);
    Subject toEntity (UpdateSubjectDto updateSubjectDto);
    Subject toEntity (FullOutputSubjectDto fullOutPutSubjectDto);
    Subject toEntity (SimpleOutputSubjectDto simpleOutPutSubjectDto);

    CreateSubjectDto SubjectToCreateSubjectDto ( Subject subject);
    UpdateSubjectDto SubjectToUpdateSubjectDto ( Subject subject);
    FullOutputSubjectDto SubjectToFullOutputSubjectDto (Subject subject);
    SimpleOutputSubjectDto SubjectToSimpleOutputSubjectDto (Subject subject);
}
