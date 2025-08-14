package com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output;

import lombok.Data;

import java.util.List;

@Data
public class FullOutputTeacherDto extends TeacherOutputDto{
    private List<SimpleOutputTeacherDto> studentsDtos;
}
