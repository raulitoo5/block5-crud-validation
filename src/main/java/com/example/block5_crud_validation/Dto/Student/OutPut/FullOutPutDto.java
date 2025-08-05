package com.example.block5_crud_validation.Dto.Student.OutPut;

import com.example.block5_crud_validation.Entity.Branch;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Teacher;
import lombok.Data;

@Data
public class FullOutPutDto {
//    private Person personDTO;
    private double numHoursWeek;
    private String comments;
//    private Teacher teacherDTO;
    // private List<SubjectDto> subjects;
    private Branch branch;
}
