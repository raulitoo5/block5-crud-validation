package com.example.block5_crud_validation.Dto.Teacher.Output;

import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import lombok.Data;

import java.util.List;

@Data
public class FullOutputTeacherDto extends TeacherOutputDto{
    private List<SimpleOutputTeacherDto> studentsDtos;
}
