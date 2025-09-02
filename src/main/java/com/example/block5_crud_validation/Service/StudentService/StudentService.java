package com.example.block5_crud_validation.Service.StudentService;

import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    Boolean save(CreateStudentDto createStudentDto);
    UpdateStudentDto updateStudent(UpdateStudentDto updateStudentDto);
    Boolean delete(int id);
    StudentOutputDto findStudentById(int id, String type);
    List<StudentOutputDto> findAll();
    Boolean isAnyStudentAssociatedWithPersonId(int person_id);
}
