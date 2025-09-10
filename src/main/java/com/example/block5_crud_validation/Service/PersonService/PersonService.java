package com.example.block5_crud_validation.Service.PersonService;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public interface PersonService {
    Boolean save(CreatePersonDto createPersonDto) throws Exception;
    Person modifyPerson(UpdatePersonDto updatePersonDto);
    Boolean deletePerson(int id) throws Exception;
    SimpleOutputPersonDto getPersonById(int id);
    SimpleOutputPersonDto getPersonByName(String name);
    List<SimpleOutputPersonDto> getAllPersons();
    List<SimpleOutputPersonDto> findPersonByParam(HashMap<String, Object> data);
}
