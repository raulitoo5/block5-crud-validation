package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Service.PersonServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class personController {

    @Autowired
    private PersonServiceImpl personServiceImpl;

    private Person save(@RequestBody Person person){
        personServiceImpl.save(person);
        return person;
    }

    // Id must not be modificable
    private Person modifyPerson(Integer id, String name, Integer age, String city){
        return personServiceImpl.modifyPerson(id, name, age, city);
    }

    private void deletePerson(int id){
        personServiceImpl.deletePerson(id);
    }

    private Optional<Person> getPersonById(int id){
        return personServiceImpl.getPersonById(id);
    }

    private Person findPersonByName(String name){
        return personServiceImpl.getPersonByName(name);
    }

    private List<Person> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }

}
