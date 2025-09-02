package com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person;

import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import com.example.block5_crud_validation.Infraestructure.Teacher.Jpa.Teacher.TeacherJpa;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="Person")
public class PersonJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String username;
    private String password;
    private String name;
    private String surname;
    private String companyEmail;
    private String city;
    private boolean active;
    private LocalDate createdDate;
    private String imageUrl;
    private LocalDate terminationDate;

    @OneToOne(mappedBy = "personJpa")
    @ToString.Exclude
    private StudentJpa studentJpa;

    @OneToOne(mappedBy = "personJpa")
    @ToString.Exclude
    private TeacherJpa teacherJpa;
}
