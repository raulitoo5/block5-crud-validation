package com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Output;

import lombok.Data;

@Data
public class PersonOutputDto {
    protected String username;
    protected String name;
    protected String surname;
    protected String companyEmail;
    protected String city;
    protected String imageUrl;
}
