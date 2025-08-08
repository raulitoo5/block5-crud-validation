package com.example.block5_crud_validation.Dto.Teacher.Output;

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
