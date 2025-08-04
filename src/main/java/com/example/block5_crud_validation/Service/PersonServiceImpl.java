package com.example.block5_crud_validation.Service;

import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository personRepository;

    @Override
    public Person save(Person person) {
        personRepository.save(person);

        return person;
    }

    @Override
    public Person modifyPerson(Integer id, String name, Integer age, String city){

        Optional<Person> person = Optional.of(new Person());
        if(!id.equals("") || id.equals(null)){
            return null;
        } else{
            person = personRepository.findById(id);
        }

        if(!name.equals("") && !name.equals(null)){
            person.get().setName(name);
        }

        if(!age.equals(null)){
             person.get().setAge(age);
        }

        if(!city.equals("") && !city.equals(null)){
            person.get().setCity(city);
        }

        return personRepository.save(person.get());
    }

    @Override
    public void deletePerson(int id) {
        personRepository.deleteById(id);
    }

    @Override
    public Optional<Person> getPersonById(int id) {
        return personRepository.findById(id);
    }

    @Override
    public Person getPersonByName(String name) {
        return personRepository.findPersonByName(name);
    }

    @Override
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }
}
