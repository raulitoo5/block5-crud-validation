package com.example.block5_crud_validation.Service.PersonService;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    Boolean save(CreatePersonDto createPersonDto) throws Exception;
    SimpleOutputPersonDto modifyPerson(UpdatePersonDto updatePersonDto, Long id) throws EntityNotFoundException;
    Boolean deletePerson(Long id) throws EntityNotFoundException, AssignedConstraintViolationException, Exception;
    Optional<SimpleOutputPersonDto> getPersonById(Long id) throws EntityNotFoundException;
    SimpleOutputPersonDto getPersonByName(String name) throws EntityNotFoundException;
    List<SimpleOutputPersonDto> getAllPersons() throws EntityNotFoundException;
}
