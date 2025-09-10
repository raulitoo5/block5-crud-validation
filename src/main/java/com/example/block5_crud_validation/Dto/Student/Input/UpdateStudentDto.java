package com.example.block5_crud_validation.Dto.Student.Input;

import com.example.block5_crud_validation.Entity.enums.Branch;
import com.example.block5_crud_validation.Utils.Messages;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStudentDto {
    @NotNull(message = Messages.STUDENT_ID_MANDATORY)
    private Integer id;
    private int person_id;
    private int numHoursWeek;
    private String comments;
    private int teacher_id;
    private Branch branch;
}
