package com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut;

import lombok.Data;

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
