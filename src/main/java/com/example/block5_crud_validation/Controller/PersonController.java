package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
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
    public ResponseEntity<Boolean> save(@Valid @RequestBody CreatePersonDto createPersonDto){
        if(personServiceImpl.save(createPersonDto)){
            return ResponseEntity.ok(true);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/update")
    // Id must not be modificable
    public ResponseEntity<SimpleOutputPersonDto> modifyPerson(@Valid @RequestBody UpdatePersonDto updatePersonDto){
        try{
            SimpleOutputPersonDto person1 = personMapper.toSimpleOutputPersonDto(personServiceImpl.modifyPerson(updatePersonDto));
            return ResponseEntity.ok(person1);
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deletePerson(@PathVariable int id){
        try{
            return ResponseEntity.ok(personServiceImpl.deletePerson(id));
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<SimpleOutputPersonDto> getPersonById(@PathVariable int id){
        try{
            Optional<SimpleOutputPersonDto> person = personServiceImpl.getPersonById(id);
            return ResponseEntity.ok(person.get());
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<SimpleOutputPersonDto> findPersonByName(@PathVariable String name){
        try{
            SimpleOutputPersonDto getPersonDto = personServiceImpl.getPersonByName(name);
            return ResponseEntity.ok(getPersonDto);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public List<SimpleOutputPersonDto> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }

}
