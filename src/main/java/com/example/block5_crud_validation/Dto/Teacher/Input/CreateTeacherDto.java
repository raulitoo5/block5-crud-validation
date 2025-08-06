package com.example.block5_crud_validation.Dto.Teacher.Input;

import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
public class CreateTeacherDto {
    private GetPersonDto personDto;
    private String comments;
    private String branch;
    private List<SimpleOutputSubjectDto> subjects;
}
