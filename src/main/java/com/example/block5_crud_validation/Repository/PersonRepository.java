package com.example.block5_crud_validation.Repository;

import com.example.block5_crud_validation.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {
    @Query(value="SELECT p FROM Person p WHERE name=?1")
    Person findPersonByName(String name);
}
