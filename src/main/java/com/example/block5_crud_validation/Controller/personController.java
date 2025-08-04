package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Service.PersonServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class personController {

    @Autowired
    private PersonServiceImpl personServiceImpl;

    @PostMapping
    private Person save(@RequestBody Person person){
        personServiceImpl.save(person);
        return person;
    }

    @PostMapping("/update")
    // Id must not be modificable
    private Person modifyPerson(@RequestBody Person person){
        return personServiceImpl.modifyPerson(person);
    }

    @PostMapping("/delete/{id}")
    private void deletePerson(@PathVariable int id){
        personServiceImpl.deletePerson(id);
    }

    @GetMapping("/{id}")
    private Optional<Person> getPersonById(@PathVariable int id){
        return personServiceImpl.getPersonById(id);
    }

    @GetMapping("/name/{name}")
    private Person findPersonByName(@PathVariable String name){
        return personServiceImpl.getPersonByName(name);
    }

    @GetMapping
    private List<Person> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }

}
