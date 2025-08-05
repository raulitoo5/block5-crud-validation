package com.example.block5_crud_validation.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.stereotype.Component;

// At first, I only had four attributes for the Person (name, age, and city),
// and in the update method, I was validating only those four parameters.
// So, the Update DTO will only include those four fields.
@Data
@Component
public class UpdatePersonDto {

    @NotNull(message = "Id must not be empty")
    private Integer id;

    private String username;

    private String password;

    private String name;

    private String surname;

    private String city;
    private String imageUrl;
}

