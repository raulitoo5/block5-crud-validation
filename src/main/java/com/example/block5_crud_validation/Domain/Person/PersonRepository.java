package com.example.block5_crud_validation.Domain.Person;

import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;

public interface PersonRepository{
    Person findById(int id);
    Person findFirstByName(String name);
    Person save(PersonJpa person);
    void deleteById(int id);
}
