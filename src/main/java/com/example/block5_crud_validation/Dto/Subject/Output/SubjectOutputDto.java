package com.example.block5_crud_validation.Dto.Subject.Output;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SubjectOutputDto {
    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;
}
