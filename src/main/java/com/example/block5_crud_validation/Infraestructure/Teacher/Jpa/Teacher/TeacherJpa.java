package com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.Teacher;
import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Teacher")
public class TeacherJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "person_id")
    @ToString.Exclude
    private PersonJpa personJpa;
    private String comments;

    private String branch;

    @OneToMany(mappedBy = "teacherJpa")
    @ToString.Exclude
    private List<StudentJpa> studentsJpa;

}
