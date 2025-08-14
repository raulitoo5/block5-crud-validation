package com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output;

import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut.FullOutPutStudentDto;
import lombok.Getter;
import lombok.Setter;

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
