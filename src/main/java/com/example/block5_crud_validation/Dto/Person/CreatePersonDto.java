package com.example.block5_crud_validation.Dto.Person;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.sql.Date;

@Data
@Component
public class CreatePersonDto {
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
