package com.example.block5_crud_validation.Dto.Teacher.Output;

import lombok.Data;

import java.util.List;

@Data
public class FullOutputTeacherDto extends TeacherOutputDto{
    private List<SimpleOutputTeacherDto> studentsDtos;
}
