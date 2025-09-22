package com.example.block5_crud_validation.Dto.Subject.Input;

import com.example.block5_crud_validation.Utils.Messages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CreateSubjectDto {

    @NotBlank(message = Messages.MANDATORY_SUBJECT)
    private String subject;
    private String comments;
    @NotNull(message = Messages.INITIALDATE_MANDATORY)
    private LocalDate initialDate;
    private LocalDate finishDate;
}
