package com.example.block5_crud_validation.Dto.Student.OutPut;

import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Entity.enums.Branch;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
public class FullOutPutStudentDto extends StudentOutputDto {
        private GetPersonDto personDTO;
        private SimpleOutputTeacherDto teacherDto;
        private List<SimpleOutputSubjectDto> subjectsDtos;
}
