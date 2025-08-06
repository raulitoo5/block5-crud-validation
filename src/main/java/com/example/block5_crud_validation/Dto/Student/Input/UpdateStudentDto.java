package com.example.block5_crud_validation.Dto.Student.Input;

import com.example.block5_crud_validation.Entity.enums.Branch;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Builder
@Component
public class UpdateStudentDto {
    @NotNull(message = "Id is mandatory if you want to modify a student")
    private Integer id;
    private int person_id;
    private int numHoursWeek;
    private String comments;
    private int teacher_id;
    private Branch branch;
}
