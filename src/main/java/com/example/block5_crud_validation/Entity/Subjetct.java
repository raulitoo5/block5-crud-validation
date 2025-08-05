package com.example.block5_crud_validation.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.yaml.snakeyaml.events.Event;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Subjetct {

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
