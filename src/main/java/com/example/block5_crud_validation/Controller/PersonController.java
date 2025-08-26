package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Service.PersonService.PersonServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    //CHECKED. It works correctly
    @CrossOrigin(origins = {"https://codepen.io", "https://cdpn.io"})
    @PostMapping
    public ResponseEntity<Boolean> save(@Valid @RequestBody CreatePersonDto createPersonDto){
        personServiceImpl.save(createPersonDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    //CHECKED. It works correctly
    @PutMapping("/update")
    // Id must not be modificable
    public ResponseEntity<SimpleOutputPersonDto> modifyPerson(@Valid @RequestBody UpdatePersonDto updatePersonDto){
        SimpleOutputPersonDto person1 = personMapper.toSimpleOutputPersonDto(personServiceImpl.modifyPerson(updatePersonDto));
        return ResponseEntity.ok(person1);
    }

    // CHECKED. It works correctly
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deletePerson(@PathVariable int id){
        return ResponseEntity.ok(personServiceImpl.deletePerson(id));
    }

    // CHECKED. It works correctly
    @GetMapping("/{id}")
    public ResponseEntity<SimpleOutputPersonDto> getPersonById(@PathVariable int id){
        Optional<SimpleOutputPersonDto> person = personServiceImpl.getPersonById(id);
        return ResponseEntity.ok(person.get());
    }

    // CHECKED. It works correctly
    @GetMapping("/name/{name}")
    public ResponseEntity<SimpleOutputPersonDto> findPersonByName(@PathVariable String name){
        SimpleOutputPersonDto getPersonDto = personServiceImpl.getPersonByName(name);
        return ResponseEntity.ok(getPersonDto);
    }

    // CHECKED. It works correctly
    @CrossOrigin(origins = {"https://codepen.io", "https://cdpn.io"})
    @GetMapping
    public List<SimpleOutputPersonDto> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }
}
