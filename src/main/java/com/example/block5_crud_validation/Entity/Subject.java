package com.example.block5_crud_validation.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String subject;
    private String comments;
    private LocalDate initialDate;
    private LocalDate finishDate;

    @ManyToMany(mappedBy = "subjects")
    private List<Student> students;
}
