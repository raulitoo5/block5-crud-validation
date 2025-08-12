package com.example.block5_crud_validation.Entity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "person_id")
    @ToString.Exclude
    private Person person;
    private String comments;

    private String branch;

    @OneToMany(mappedBy = "teacher")
    @ToString.Exclude
    private List<Student> students;

}
