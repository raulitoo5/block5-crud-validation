package com.example.block5_crud_validation.Dto.Teacher.Input;

import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import lombok.Data;

import java.util.List;

@Data
public class CreateTeacherDto {
    private GetPersonDto personDto;
    private String comments;
    private String branch;
    private List<SimpleOutputSubjectDto> subjects;
}
