package com.example.block5_crud_validation.Dto.Teacher.Input;

import com.example.block5_crud_validation.Utils.Messages;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateTeacherDto {
    @NotNull(message = Messages.ID_MANDATORY)
    private Long id;
    private Long person_id;
    private String comments;
    private String branch;
}
