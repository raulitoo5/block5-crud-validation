package com.example.block5_crud_validation.Dto.Subject.Output;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

public class SubjectOutputDto {
    protected String subject;
    protected String comments;
    protected LocalDate initialDate;
    protected LocalDate finishDate;
}
