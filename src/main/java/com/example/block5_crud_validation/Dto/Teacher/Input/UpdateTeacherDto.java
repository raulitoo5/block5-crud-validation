package com.example.block5_crud_validation.Dto.Teacher.Input;

import lombok.Data;

@Data
public class UpdateTeacherDto {
    private Integer id;
    private Integer person_id;
    private String comments;
    private String branch;
}
