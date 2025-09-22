package com.example.block5_crud_validation.Repository;

import com.example.block5_crud_validation.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    Optional<Person> findFirstByName(String name);
}
