package com.example.block5_crud_validation.Entity;

import com.example.block5_crud_validation.Utils.Messages;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = Messages.USERNAME_MANDATORY)
    private String username;

    @NotBlank(message = Messages.PASSWORD_MANDATORY)
    private String password;

    @NotBlank(message = Messages.NAME_MANDATORY)
    private String name;

    @NotBlank(message = Messages.SURNAME_MANDATORY)
    private String surname;

    @Email
    @NotBlank(message = Messages.COMPANY_EMAIL_MANDATORY)
    private String companyEmail;
    private String city;
    private boolean active;
    private LocalDate createdDate;
    private String imageUrl;
    private LocalDate terminationDate;

    @OneToOne(mappedBy = "person")
    @ToString.Exclude
    private Student student;

    @OneToOne(mappedBy = "person")
    @ToString.Exclude
    private Teacher teacher;
}
