package com.example.block5_crud_validation.Repository;

import com.example.block5_crud_validation.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {
    Person findFirstByName(String name);
    Optional<Person> findFirstByUsername(String username);
}
