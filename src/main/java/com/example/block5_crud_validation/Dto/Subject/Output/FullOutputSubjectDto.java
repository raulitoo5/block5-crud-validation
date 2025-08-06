package com.example.block5_crud_validation.Dto.Subject.Output;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Data
@Component
public class FullOutputSubjectDto {
    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;
    // private List<StudentDto> studentsDto;
}
