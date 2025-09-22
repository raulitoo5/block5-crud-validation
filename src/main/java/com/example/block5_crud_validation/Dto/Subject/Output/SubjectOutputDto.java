package com.example.block5_crud_validation.Dto.Subject.Output;

import lombok.Data;

import java.time.LocalDate;

@Data
public class SubjectOutputDto {
    protected String subject;
    protected String comments;
    protected LocalDate initialDate;
    protected LocalDate finishDate;

}
