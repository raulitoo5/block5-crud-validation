package com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Data
public class SubjectOutputDto {
    protected String subject;
    protected String comments;
    protected LocalDate initialDate;
    protected LocalDate finishDate;

    @Override
    public String toString() {
        return "SubjectOutputDto{" +
                "subject='" + subject + '\'' +
                ", comments='" + comments + '\'' +
                ", initialDate=" + initialDate +
                ", finishDate=" + finishDate +
                '}';
    }
}
