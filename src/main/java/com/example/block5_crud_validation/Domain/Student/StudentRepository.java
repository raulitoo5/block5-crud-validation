package com.example.block5_crud_validation.Domain.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);
    Optional<Student> findById(Integer id);
    List<Student> findAll();
    void deleteById(Integer id);
    // Aquí puedes agregar métodos específicos del dominio
    List<Student> findByTeacherId(Integer teacherId);
}
