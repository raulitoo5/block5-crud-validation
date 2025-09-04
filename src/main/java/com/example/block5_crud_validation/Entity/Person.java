package com.example.block5_crud_validation.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Person {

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
    private boolean admin;

    @OneToOne(mappedBy = "person")
    @ToString.Exclude
    private Student student;

    @OneToOne(mappedBy = "person")
    @ToString.Exclude
    private Teacher teacher;
}
