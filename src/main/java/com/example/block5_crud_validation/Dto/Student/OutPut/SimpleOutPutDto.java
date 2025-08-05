package com.example.block5_crud_validation.Dto.Student.OutPut;

import com.example.block5_crud_validation.Entity.Branch;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Teacher;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SimpleOutPutDto {
    private Person person_id;
    private double numHoursWeek;
    private String comments;
    private Teacher teacher_id;
    private Branch branch;
}
