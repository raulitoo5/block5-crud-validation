package com.example.block5_crud_validation.Dto.Person.Input;

import com.example.block5_crud_validation.Utils.Messages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.sql.Date;

@Data
public class CreatePersonDto {

    @NotBlank(message = Messages.USERNAME_MANDATORY)
    @Size(min=6, max=10, message = Messages.USERNAME_SIZE)
    private String username;

    @NotBlank(message = Messages.PASSWORD_MANDATORY)
    private String password;

    @NotBlank(message = Messages.NAME_MANDATORY)
    private String name;

    private String surname;

    @NotBlank(message = Messages.SURNAME_MANDATORY)
    private String companyEmail;

    @NotBlank(message = Messages.COMPANY_EMAIL_MANDATORY)
    private String city;

    private boolean active;

    private Date createdDate;

    private String imageUrl;
    private Date terminationDate;
}
