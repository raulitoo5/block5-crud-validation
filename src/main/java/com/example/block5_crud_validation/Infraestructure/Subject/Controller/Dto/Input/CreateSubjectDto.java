package com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateSubjectDto {

    @NotBlank(message = "Subject is mandatory")
    private String subject;
    private String comments;
    @NotNull(message = "Initial date is mandatory")
    private LocalDate initialDate;
    private LocalDate finishDate;
}
