package com.example.block5_crud_validation.Infraestructure.Person.Jpa;

import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepositoryJpa extends JpaRepository<PersonJpa, Integer> {
    PersonJpa findFirstByName(String name);
}
