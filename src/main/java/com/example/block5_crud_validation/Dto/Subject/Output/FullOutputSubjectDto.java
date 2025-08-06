package com.example.block5_crud_validation.Dto.Subject.Output;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Data
@Component
public class FullOutputSubjectDto extends SubjectOutputDto {
    private List<SimpleOutPutStudentDto> studentsDto;
}
