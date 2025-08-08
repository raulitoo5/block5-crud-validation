package com.example.block5_crud_validation.Dto.Student.OutPut;

import com.example.block5_crud_validation.Entity.enums.Branch;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Teacher;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class SimpleOutPutStudentDto extends StudentOutputDto {

    @Override
    public String toString() {
        return "ClassName{" +
                "person_id=" + person_id +
                ", numHoursWeek=" + numHoursWeek +
                ", comments='" + comments + '\'' +
                ", teacher_id=" + teacher_id +
                ", branch=" + branch +
                '}';
    }
}
