package com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input;

import lombok.Data;

@Data
public class CreateTeacherDto {
    private int person_id;
    private String comments;
    private String branch;
}
