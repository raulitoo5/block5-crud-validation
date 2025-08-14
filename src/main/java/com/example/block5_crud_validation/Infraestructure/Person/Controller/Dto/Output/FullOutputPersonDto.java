package com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Output;

import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.SimpleOutputTeacherDto;
import lombok.Data;

@Data
public class FullOutputPersonDto extends PersonOutputDto{
    private SimpleOutPutStudentDto studentDto;
    private SimpleOutputTeacherDto teacherDto;
}
