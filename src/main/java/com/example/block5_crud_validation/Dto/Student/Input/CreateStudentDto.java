package com.example.block5_crud_validation.Dto.Student.Input;

import com.example.block5_crud_validation.Entity.enums.Branch;
import com.example.block5_crud_validation.Utils.Messages;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateStudentDto {

    private Integer person_id;

    @NotNull(message = Messages.NUM_HOURS_WEEK_MANDATORY)
    private double numHoursWeek;
    private String comments;
    private int teacher_id;
    // We don’t include the list of subjects in this DTO because we want to separate responsibilities.
    // With this DTO, we first create the student, and then, using another endpoint, we associate
    // the student with their subjects.

    //    private List<Subjetct> subjects;

    @NotNull(message = Messages.BRANCH_MANDATORY)
    private Branch branch;

}
