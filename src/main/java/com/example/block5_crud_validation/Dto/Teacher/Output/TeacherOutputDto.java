package com.example.block5_crud_validation.Dto.Teacher.Output;

import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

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
