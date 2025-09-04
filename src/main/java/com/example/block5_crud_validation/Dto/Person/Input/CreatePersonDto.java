package com.example.block5_crud_validation.Dto.Person.Input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.sql.Date;

@Data
public class CreatePersonDto {

    @NotBlank(message = "User name is mandatory")
    @Size(min=6, max=10, message = "Username debe tener entre 6 y 10 caracteres")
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

    private boolean active;

    private Date createdDate;

    private String imageUrl;
    private Date terminationDate;
    private Boolean admin;
}
