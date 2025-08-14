package com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input;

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
