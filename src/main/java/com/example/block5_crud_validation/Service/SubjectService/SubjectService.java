package com.example.block5_crud_validation.Service.SubjectService;

import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;

import java.util.List;

public interface SubjectService {
    Boolean save(CreateSubjectDto createSubjectDto);
    UpdateSubjectDto updateSubject(UpdateSubjectDto updateSubjectDto, Long id);
    Boolean delete(Long id);
    SubjectOutputDto findSubjectById(Long id, String outputType);
    Boolean assignSubjectsToStudent(List<CreateSubjectDto> subjects, Long idStudent);
    Boolean deleteSubjectsFromStudent(List<SimpleOutputSubjectDto> subjects, Long idStudent);
    List<SimpleOutputSubjectDto> getAllSubjectsByStudentId(Long idStudent);
    SubjectOutputDto getSubjectByName(String name);
}
