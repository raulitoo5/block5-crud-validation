package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Service.PersonServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class personController {

    @Autowired
    private PersonServiceImpl personServiceImpl;

    @PostMapping
    private Person save(@Valid @RequestBody Person person){
        personServiceImpl.save(person);
        return person;
    }

    @PostMapping("/update")
    // Id must not be modificable
    private ResponseEntity<Person> modifyPerson(@Valid @RequestBody Person person){
        try{
            Person person1 = personServiceImpl.modifyPerson(person);
            return ResponseEntity.ok(person1);
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/delete/{id}")
    private void deletePerson(@PathVariable int id){
        personServiceImpl.deletePerson(id);
    }

    @GetMapping("/{id}")
    private ResponseEntity<Person> getPersonById(@PathVariable int id){
        try{
            Optional<Person> person = personServiceImpl.getPersonById(id);
            return ResponseEntity.ok(person.get());
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/name/{name}")
    private ResponseEntity<Person> findPersonByName(@PathVariable String name){
        try{
            Person person = personServiceImpl.getPersonByName(name);
            return ResponseEntity.ok(person);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    private List<Person> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }

}
