package com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output;

import lombok.Data;

@Data
public class SimpleOutputTeacherDto extends TeacherOutputDto{
    @Override
    public String toString() {
        return "SimpleOutputTeacherDto{" +
                "person_id=" + person_id +
                ", comments='" + comments + '\'' +
                ", branch='" + branch + '\'' +
                '}';
    }
}
