package com.example.block5_crud_validation.Application.Person.PersonService;

import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Input.CreatePersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Input.UpdatePersonDto;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    Boolean save(CreatePersonDto createPersonDto);
    PersonJpa modifyPerson(UpdatePersonDto updatePersonDto);
    Boolean deletePerson(int id);
    Optional<SimpleOutputPersonDto> getPersonById(int id);
    SimpleOutputPersonDto getPersonByName(String name);
    List<SimpleOutputPersonDto> getAllPersons();
}
