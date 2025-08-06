package com.example.block5_crud_validation.Service.SubjectService;


import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;


public interface SubjectService {
    Boolean save(CreateSubjectDto createSubjectDto);
    UpdateSubjectDto updateSubject(UpdateSubjectDto updateSubjectDto);
    Boolean delete(int id);
    SubjectOutputDto findSubjectById(int id);
}
