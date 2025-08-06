package com.example.block5_crud_validation.Dto.Student.OutPut;

import com.example.block5_crud_validation.Entity.enums.Branch;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Teacher;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class SimpleOutPutStudentDto {
    private Person person_id;
    private double numHoursWeek;
    private String comments;
    private Teacher teacher_id;
    private Branch branch;
}
