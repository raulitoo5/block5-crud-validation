package com.example.block5_crud_validation.Application.Subject.Mapper;

import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.FullOutputSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Jpa.Subject.SubjectJpa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubjectMapper {

    SubjectJpa toEntity (CreateSubjectDto createSubjectDto);
    SubjectJpa toEntity (UpdateSubjectDto updateSubjectDto);

    @Mapping(target="studentsJpa", source = "studentsDto")
    SubjectJpa toEntity (FullOutputSubjectDto fullOutPutSubjectDto);

    SubjectJpa toEntity (SimpleOutputSubjectDto simpleOutPutSubjectDto);
    SubjectJpa toEntity (SubjectOutputDto subjectOutputDto);

    CreateSubjectDto SubjectToCreateSubjectDto ( SubjectJpa subjectJpa);
    UpdateSubjectDto SubjectToUpdateSubjectDto ( SubjectJpa subjectJpa);

    @Mapping(target="subject", source="subject")
    @Mapping(target="comments", source="comments")
    @Mapping(target="initialDate", source="initialDate")
    @Mapping(target="finishDate", source="finishDate")
    @Mapping(target="studentsDto", source="studentsJpa")
    FullOutputSubjectDto SubjectToFullOutputSubjectDto (SubjectJpa subjectJpa);

    @Mapping(target="subject", source="subject")
    @Mapping(target="comments", source="comments")
    @Mapping(target="initialDate", source="initialDate")
    @Mapping(target="finishDate", source="finishDate")
    SimpleOutputSubjectDto SubjectToSimpleOutputSubjectDto (SubjectJpa subjectJpa);

    SubjectOutputDto SubjectToSubjectOutputDto (SubjectJpa subjectJpa);

}
