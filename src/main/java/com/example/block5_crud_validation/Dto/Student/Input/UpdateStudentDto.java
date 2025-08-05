package com.example.block5_crud_validation.Dto.Student.Input;

import com.example.block5_crud_validation.Entity.Branch;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateStudentDto {
    @NotNull(message = "Id is mandatory if you want to modify a student")
    private Integer id;
    private int numHoursWeek;
    private String comments;
    private int teacher_id;
    private Branch branch;
}
