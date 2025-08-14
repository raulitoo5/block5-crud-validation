package com.example.block5_crud_validation.Domain.Teacher;

import com.example.block5_crud_validation.Domain.Student.Student;

import java.util.List;
import java.util.Optional;

public interface TeacherRepository {
    Teacher save(Teacher teacher);
    Optional<Teacher> findById(Integer id);
    List<Teacher> findAll();
    void deleteById(Integer id);
    // Aquí puedes agregar métodos específicos del dominio
    List<Teacher> findByTeacherId(Integer teacherId);
}
