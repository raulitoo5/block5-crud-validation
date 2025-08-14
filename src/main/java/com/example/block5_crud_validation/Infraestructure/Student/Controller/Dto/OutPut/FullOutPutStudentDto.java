package com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut;

import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.SimpleOutputTeacherDto;
import lombok.Data;

import java.util.List;

@Data
public class FullOutPutStudentDto extends StudentOutputDto {
        private int id;
        private SimpleOutputPersonDto personDTO;
        private SimpleOutputTeacherDto teacherDto;
        private List<SimpleOutputSubjectDto> subjectsDtos;
}
