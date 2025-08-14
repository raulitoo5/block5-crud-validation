package com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.Input;

import com.example.block5_crud_validation.Domain.enums.Branch;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStudentDto {
    @NotNull(message = "Id is mandatory if you want to modify a student")
    private Integer id;
    private int person_id;
    private int numHoursWeek;
    private String comments;
    private int teacher_id;
    private Branch branch;
}
