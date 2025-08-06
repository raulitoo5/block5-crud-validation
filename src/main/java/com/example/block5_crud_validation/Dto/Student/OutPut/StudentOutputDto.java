package com.example.block5_crud_validation.Dto.Student.OutPut;


import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Entity.enums.Branch;
import org.springframework.stereotype.Component;

@Component
public class StudentOutputDto {
    private Person person_id;
    private double numHoursWeek;
    private String comments;
    private Teacher teacher_id;
    private Branch branch;
}
