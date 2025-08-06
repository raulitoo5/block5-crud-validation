package com.example.block5_crud_validation.Dto.Teacher.Input;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class UpdateTeacherDto {
    private int person_id;
    private String comments;
    private String branch;
}
