package com.example.block5_crud_validation.Domain.Subject;

import com.example.block5_crud_validation.Domain.Student.Student;

import java.util.List;
import java.util.Optional;

public interface SubjectRepository {
    Subject save(Subject subject);
    Optional<Subject> findById(Integer id);
    List<Subject> findAll();
    void deleteById(Integer id);
    // Aquí puedes agregar métodos específicos del dominio
    List<Subject> findByTeacherId(Integer teacherId);
}
