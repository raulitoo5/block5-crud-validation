package com.example.block5_crud_validation.Dto.Person.Input;

import com.example.block5_crud_validation.Utils.Messages;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

// At first, I only had four attributes for the Person (name, age, and city),
// and in the update method, I was validating only those four parameters.
// So, the Update DTO will only include those four fields.
@Data
public class UpdatePersonDto {

    @NotNull(message = Messages.ID_PERSON_MANDATORY)
    private Integer id;

    private String username;
    private String password;
    private String name;
    private String surname;
    private String city;
    private String imageUrl;
}

