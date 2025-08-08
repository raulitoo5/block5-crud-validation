package com.example.block5_crud_validation.Dto.Person.Output;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import lombok.Data;

@Data
public class FullOutputPersonDto extends PersonOutputDto{
    private SimpleOutPutStudentDto studentDto;
    private SimpleOutputTeacherDto teacherDto;
}
