package com.example.block5_crud_validation.Application.Subject.SubjectService;

import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SubjectOutputDto;

import java.util.List;

public interface SubjectService {
    Boolean save(CreateSubjectDto createSubjectDto);
    UpdateSubjectDto updateSubject(UpdateSubjectDto updateSubjectDto);
    Boolean delete(int id);
    SubjectOutputDto findSubjectById(int id, String outputType);
    Boolean assignSubjectsToStudent(List<CreateSubjectDto> subjects, int idStudent);
    Boolean deleteSubjectsFromStudent(List<SimpleOutputSubjectDto> subjects, int idStudent);
    List<SimpleOutputSubjectDto> getAllSubjectsByStudentId(int idStudent);
    SubjectOutputDto getSubjectByName(String name);
}
