package com.example.block5_crud_validation.Dto.Student.OutPut;

import com.example.block5_crud_validation.Entity.enums.Branch;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class FullOutPutStudentDto {
//    private Person personDTO;
    private double numHoursWeek;
    private String comments;
//    private Teacher teacherDTO;
    // private List<SubjectDto> subjects;
    private Branch branch;
}
