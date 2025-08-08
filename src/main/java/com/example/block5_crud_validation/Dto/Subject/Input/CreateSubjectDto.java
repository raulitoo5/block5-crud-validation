package com.example.block5_crud_validation.Dto.Subject.Input;

import com.example.block5_crud_validation.Entity.Student;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Data
public class CreateSubjectDto {

    @NotBlank(message = "Subject is mandatory")
    private String subject;
    private String comments;
    @NotNull(message = "Initial date is mandatory")
    private LocalDate initialDate;
    private LocalDate finishDate;
}
