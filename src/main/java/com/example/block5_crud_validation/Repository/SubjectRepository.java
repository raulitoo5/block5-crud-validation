package com.example.block5_crud_validation.Repository;

import com.example.block5_crud_validation.Entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    Subject findFirstBySubject(String name);
}
