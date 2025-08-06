package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Person.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Person.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Service.PersonService.PersonServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    @Autowired
    private PersonServiceImpl personServiceImpl;
    @Autowired
    private PersonMapper personMapper;

    @PostMapping
    public Person save(@Valid @RequestBody CreatePersonDto createPersonDto){
        personServiceImpl.save(createPersonDto);
        return personMapper.toEntity(createPersonDto);
    }

    @PutMapping("/update")
    // Id must not be modificable
    public ResponseEntity<Person> modifyPerson(@Valid @RequestBody UpdatePersonDto updatePersonDto){
        System.out.println("actualizamos");
        try{
            Person person1 = personServiceImpl.modifyPerson(updatePersonDto);
            return ResponseEntity.ok(person1);
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public void deletePerson(@PathVariable int id){
        personServiceImpl.deletePerson(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetPersonDto> getPersonById(@PathVariable int id){
        try{
            Optional<GetPersonDto> person = personServiceImpl.getPersonById(id);
            return ResponseEntity.ok(person.get());
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<GetPersonDto> findPersonByName(@PathVariable String name){
        try{
            GetPersonDto getPersonDto = personServiceImpl.getPersonByName(name);
            return ResponseEntity.ok(getPersonDto);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public List<GetPersonDto> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }

}
