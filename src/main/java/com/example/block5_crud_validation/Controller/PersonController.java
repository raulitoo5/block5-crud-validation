package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Service.PersonService.PersonServiceImpl;
import com.example.block5_crud_validation.Utils.Constans;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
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
    @GetMapping
    public List<SimpleOutputPersonDto> getAllPersons(){
        return personServiceImpl.getAllPersons();
    }

    @GetMapping("/order")
    public ResponseEntity<List<SimpleOutputPersonDto>> findPersonByParam(
            @RequestParam(required = false) String user,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String surname,
            @RequestParam(required = false) LocalDate createdDateFrom,
            @RequestParam(required = false) LocalDate createdDateTo,
            @RequestParam(required = false) String orderBy,
            // Page is the param that selects the page to show
            @RequestParam int page,
            // Size is the param that selects how many persons are shown
            @RequestParam(required = false, defaultValue = Constans.SIZE_DEFAULT_VALUE) int size

            // Example: if the database contains 20 people and we set size=5 and page=2,
            // the query will return the second group of 5 results (records 5–10).
    ) {
        // We use a HashMap<String, Object> instead of an array or list because:
        // 1. Each filter is stored as a key-value pair (e.g., "username" -> "john123"),
        //    making it clear what each value represents. With an array, we'd only have indexes (data[0], data[1]) which is harder to read.
        // 2. It is easier to extend: adding a new filter (e.g., "city") just means adding a new entry in the map,
        //    while with an array we would have to change indexes everywhere in the code.

        HashMap<String, Object> data = new HashMap<>();
        if(user != null) data.put("username", user);
        if(name != null) data.put("name", name);
        if(surname != null) data.put("surname", surname);
        if(createdDateFrom != null) data.put("createdDateFrom", createdDateFrom);
        if(createdDateTo != null) data.put("createdDateTo", createdDateTo);
        if(orderBy != null) data.put("orderBy", orderBy);

        data.put("page", page);
        data.put("size", size);

        List<SimpleOutputPersonDto> listaPersons = personServiceImpl.findPersonByParam(data);

        return ResponseEntity.ok(listaPersons);
    }
}
