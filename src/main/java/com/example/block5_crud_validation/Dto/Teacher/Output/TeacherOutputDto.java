package com.example.block5_crud_validation.Dto.Teacher.Output;

import lombok.Data;


@Data
public class TeacherOutputDto {
    protected int person_id;
    protected String comments;
    protected String branch;

    @Override
    public String toString() {
        return "SimpleOutputTeacherDto{" +
                "person_id=" + person_id +
                ", comments='" + comments + '\'' +
                ", branch='" + branch + '\'' +
                '}';
    }
}
