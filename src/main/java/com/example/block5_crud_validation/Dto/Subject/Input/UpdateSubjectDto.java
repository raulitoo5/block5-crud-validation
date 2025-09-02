package com.example.block5_crud_validation.Dto.Subject.Input;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateSubjectDto {
    private Integer id;
    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;
}
