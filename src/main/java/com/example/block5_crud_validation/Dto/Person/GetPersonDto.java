package com.example.block5_crud_validation.Dto.Person;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.sql.Date;

@Data
@Component
public class GetPersonDto {

    private String username;

    private String name;

    private String surname;

    private String companyEmail;

    private String city;

    private boolean active;

    private Date createdDate;

    private String imageUrl;
    private Date terminationDate;
}
