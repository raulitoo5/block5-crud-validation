package com.example.block5_crud_validation.Dto.Student.OutPut;

import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import lombok.Data;

import java.util.List;

@Data
public class FullOutPutStudentDto extends StudentOutputDto {
        private Long id;
        private SimpleOutputPersonDto personDTO;
        private SimpleOutputTeacherDto teacherDto;
        private List<SimpleOutputSubjectDto> subjectsDtos;
}
