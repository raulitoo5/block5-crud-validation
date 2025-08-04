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
    public Person modifyPerson(Person person){

        Optional<Person> personAux = Optional.of(new Person());
        if(!person.getId().equals("") && person.getId().equals(null)){
            return null;
        } else{
            personAux = personRepository.findById(person.getId());
        }

        if(!person.getName().isEmpty() && person.getName() != null){
            personAux.get().setName(person.getName());
        }

        if(person.getAge() != null){
             personAux.get().setAge(person.getAge());
        }

        if (person.getCity() != null && !person.getCity().isEmpty()) {
            personAux.get().setCity(person.getCity());
        }

        return personRepository.save(personAux.get());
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
