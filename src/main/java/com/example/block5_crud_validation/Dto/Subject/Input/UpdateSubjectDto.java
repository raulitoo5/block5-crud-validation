package com.example.block5_crud_validation.Dto.Subject.Input;

import com.example.block5_crud_validation.Utils.Messages;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateSubjectDto {
    @NotNull(message = Messages.ID_MANDATORY)
    private Long id;
    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;
}
