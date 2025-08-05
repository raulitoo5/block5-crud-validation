package com.example.block5_crud_validation.Service;

import com.example.block5_crud_validation.Entity.Person;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.block5_crud_validation.Dto.*;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    Person save(@RequestBody CreatePersonDto createPersonDto);
    Person modifyPerson(UpdatePersonDto updatePersonDto);
    void deletePerson(int id);
    Optional<GetPersonDto> getPersonById(int id);
    GetPersonDto getPersonByName(String name);
    List<GetPersonDto> getAllPersons();
}
