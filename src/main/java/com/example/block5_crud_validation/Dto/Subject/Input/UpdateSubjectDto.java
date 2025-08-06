package com.example.block5_crud_validation.Dto.Subject.Input;

import com.example.block5_crud_validation.Entity.Student;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Data
@Component
public class UpdateSubjectDto {
    private Integer id;
    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;
}
