package com.example.block5_crud_validation.Service;

import com.example.block5_crud_validation.Dto.Person.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Person.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonMapper personMapper;

    @Override
    public Person save(CreatePersonDto createPersonDto) {
        personRepository.save(personMapper.toEntity(createPersonDto));

        return personMapper.toEntity(createPersonDto);
    }

    @Override
    public Person modifyPerson(UpdatePersonDto updatePersonDto) {
        System.out.println("entramos en modificyperson" + updatePersonDto);
        Person person = personMapper.toEntity(updatePersonDto);
        System.out.println("la person es: " + person);
        if (person.getId() == null) {
            System.out.println("entrmaos en lnull" + person);
            return null;
        }

        Optional<Person> personAux = personRepository.findById(person.getId());

        if (personAux.isEmpty()) {
            return null;
        }

        // Usamos .get() porque ya comprobamos que el Optional no está vacío
        Person existingPerson = personAux.get();

        if (person.getUsername() != null && !person.getUsername().isBlank()) {
            existingPerson.setUsername(person.getUsername());
        }

        if (person.getPassword() != null && !person.getPassword().isBlank()) {
            existingPerson.setPassword(person.getPassword());
        }

        if (person.getName() != null && !person.getName().isBlank()) {
            existingPerson.setName(person.getName());
        }

        if (person.getSurname() != null && !person.getSurname().isBlank()) {
            existingPerson.setSurname(person.getSurname());
        }

        if (person.getCity() != null && !person.getCity().isBlank()) {
            existingPerson.setCity(person.getCity());
        }

        if (person.getImageUrl() != null && !person.getImageUrl().isBlank()) {
            existingPerson.setImageUrl(person.getImageUrl());
        }

        System.out.println("la person es: " + existingPerson);
        return personRepository.save(existingPerson);
    }

    @Override
    public void deletePerson(int id) {
        personRepository.deleteById(id);
    }

    @Override
    public Optional<GetPersonDto> getPersonById(int id) {
        return personRepository.findById(id).map(personMapper::toGetDto);
    }

    @Override
    public GetPersonDto getPersonByName(String name) {
        return personMapper.toGetDto(personRepository.findPersonByName(name));
    }

    @Override
    public List<GetPersonDto> getAllPersons() {
        System.out.println(personRepository.findAll());
        return personRepository.findAll()
                .stream()
                .map(p -> personMapper.toGetDto(p))
                .toList();
    }
}
