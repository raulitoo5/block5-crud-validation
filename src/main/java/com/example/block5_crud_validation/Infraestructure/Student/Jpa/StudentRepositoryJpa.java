package com.example.block5_crud_validation.Infraestructure.Student.Jpa;

import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepositoryJpa extends JpaRepository<StudentJpa, Integer> {
}
