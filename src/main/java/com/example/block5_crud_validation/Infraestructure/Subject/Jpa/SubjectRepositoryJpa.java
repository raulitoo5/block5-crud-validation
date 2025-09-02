package com.example.block5_crud_validation.Infraestructure.Subject.Jpa;

import com.example.block5_crud_validation.Infraestructure.Subject.Jpa.Subject.SubjectJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepositoryJpa extends JpaRepository<SubjectJpa, Integer> {
    SubjectJpa findFirstBySubject(String name);
}
