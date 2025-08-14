package com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut;

import com.example.block5_crud_validation.Domain.enums.Branch;
import lombok.Data;

@Data
public class StudentOutputDto {
    protected Integer person_id;
    protected double numHoursWeek;
    protected String comments;
    protected Integer teacher_id;
    protected Branch branch;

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
