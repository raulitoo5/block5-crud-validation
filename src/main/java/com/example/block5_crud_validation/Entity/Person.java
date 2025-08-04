package com.example.block5_crud_validation.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "User name is mandatory")
    @Size(min=6, max=10)
    private String username;

    @NotBlank(message = "Password is mandatory")
    private String password;

    @NotBlank(message = "Name is mandatory")
    private String name;

    private String surname;

    @NotBlank(message = "Company email is mandatory")
    private String companyEmail;

    @NotBlank(message = "City is mandatory")
    private String city;

    @NotBlank(message = "Is active is mandatory")
    private boolean active;

    @NotBlank(message = "Created date is mandatory")
    private Date createdDate;

    private String imageUrl;
    private Date terminationDate;

}
