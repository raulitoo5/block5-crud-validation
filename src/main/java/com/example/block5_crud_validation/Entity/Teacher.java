package com.example.block5_crud_validation.Entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "person_id")
    private Person person;
    private String comments;

    private String branch;

    @OneToMany(mappedBy = "teacher")
    private List<Student> students;
}
