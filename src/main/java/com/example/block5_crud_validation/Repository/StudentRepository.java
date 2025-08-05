package com.example.block5_crud_validation.Repository;

import com.example.block5_crud_validation.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
