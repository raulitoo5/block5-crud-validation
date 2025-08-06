package com.example.block5_crud_validation.Service.PersonService;

import com.example.block5_crud_validation.Dto.Person.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Person.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    Boolean save(CreatePersonDto createPersonDto);
    Person modifyPerson(UpdatePersonDto updatePersonDto);
    Boolean deletePerson(int id);
    Optional<GetPersonDto> getPersonById(int id);
    GetPersonDto getPersonByName(String name);
    List<GetPersonDto> getAllPersons();
}
