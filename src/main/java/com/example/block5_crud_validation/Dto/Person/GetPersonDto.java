package com.example.block5_crud_validation.Dto.Person;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.time.LocalDate;

@Data
@Component
public class GetPersonDto {

    private String username;
    private String name;
    private String surname;
    private String companyEmail;
    private String city;
    private String imageUrl;

}
