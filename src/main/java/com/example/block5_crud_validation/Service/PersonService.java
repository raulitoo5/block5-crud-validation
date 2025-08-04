package com.example.block5_crud_validation.Service;

import com.example.block5_crud_validation.Entity.Person;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    Person save(@RequestBody Person person);
    Person modifyPerson(Integer id, String name, Integer age, String city);
    void deletePerson(int id);
    Optional<Person> getPersonById(int id);
    Person getPersonByName(String name);
    List<Person> getAllPersons();
}
