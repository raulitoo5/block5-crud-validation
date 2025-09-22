package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Service.PersonService.PersonServiceImpl;
import com.example.block5_crud_validation.Utils.Constants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(Constants.ENDPOINT_PERSON)
public class PersonController {

    @Autowired
    private PersonServiceImpl personServiceImpl;

    //CHECKED. It works correctly
    @PostMapping
    public ResponseEntity<Boolean> save(@Valid @RequestBody CreatePersonDto createPersonDto) throws Exception {
        personServiceImpl.save(createPersonDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    //CHECKED. It works correctly
    @PutMapping(Constants.ENDPOINT_PERSON_UPDATE)
    // Id must not be modificable
    public ResponseEntity<SimpleOutputPersonDto> modifyPerson(@Valid @RequestBody UpdatePersonDto updatePersonDto, @PathVariable Long id){
        SimpleOutputPersonDto person1 = personServiceImpl.modifyPerson(updatePersonDto, id);
        return ResponseEntity.ok(person1);
    }

    // CHECKED. It works correctly
    @DeleteMapping(Constants.ENDPOINT_DELETE_BY_ID)
    public ResponseEntity<Boolean> deletePerson(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(personServiceImpl.deletePerson(id));
    }

    // CHECKED. It works correctly
    @GetMapping(Constants.ENDPOINT_PERSON_GETBYID)
    public ResponseEntity<SimpleOutputPersonDto> getPersonById(@PathVariable Long id){
        Optional<SimpleOutputPersonDto> person = personServiceImpl.getPersonById(id);
        return ResponseEntity.ok(person.get());
    }

    // CHECKED. It works correctly
    @GetMapping(Constants.ENDPOINT_PERSON_GETBYNAME)
    public ResponseEntity<SimpleOutputPersonDto> findPersonByName(@PathVariable String name){
        SimpleOutputPersonDto getPersonDto = personServiceImpl.getPersonByName(name);
        return ResponseEntity.ok(getPersonDto);
    }

    // CHECKED. It works correctly
    @GetMapping
    public List<SimpleOutputPersonDto> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }
}
