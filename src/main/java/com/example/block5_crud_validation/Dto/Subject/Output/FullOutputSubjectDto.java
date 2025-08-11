package com.example.block5_crud_validation.Dto.Subject.Output;

import com.example.block5_crud_validation.Dto.Student.OutPut.FullOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class FullOutputSubjectDto extends SubjectOutputDto {
    private List<FullOutPutStudentDto> studentsDto;

    @Override
    public String toString() {
        return "FullOutputSubjectDto{" +
                "studentsDto=" + studentsDto +
                ", subject='" + subject + '\'' +
                ", comments='" + comments + '\'' +
                ", initialDate=" + initialDate +
                ", finishDate=" + finishDate +
                '}';
    }
}
