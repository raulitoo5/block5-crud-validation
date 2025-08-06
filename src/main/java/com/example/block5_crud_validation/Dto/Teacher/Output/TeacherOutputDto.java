package com.example.block5_crud_validation.Dto.Teacher.Output;

import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TeacherOutputDto {
    private int person_id;
    private String comments;
    private String branch;
    private List<StudentOutputDto> studentsDtos;
}
