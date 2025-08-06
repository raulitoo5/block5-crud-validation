package com.example.block5_crud_validation.Dto.Student.Input;

import com.example.block5_crud_validation.Entity.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Builder
@Component
public class CreateStudentDto {

    private Person person_id;

    @NotNull(message = "Num hours per week is mandatory")
    private double numHoursWeek;
    private String comments;
    private Teacher teacher_id;
    // We don’t include the list of subjects in this DTO because we want to separate responsibilities.
    // With this DTO, we first create the student, and then, using another endpoint, we associate
    // the student with their subjects.


    //    private List<Subjetct> subjects;
    @NotNull(message = "Branch is mandatory")
    private Branch branch;

}
