package com.example.block5_crud_validation.Dto.Subject.Output;

import lombok.Data;

import java.time.LocalDate;

@Data
public class FullOutputSubjectDto {
    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;
    // private List<StudentDto> studentsDto;
}
