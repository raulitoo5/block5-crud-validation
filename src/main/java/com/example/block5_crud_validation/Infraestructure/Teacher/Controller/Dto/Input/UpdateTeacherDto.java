package com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class UpdateTeacherDto {
    private Integer id;
    private Integer person_id;
    private String comments;
    private String branch;
}
