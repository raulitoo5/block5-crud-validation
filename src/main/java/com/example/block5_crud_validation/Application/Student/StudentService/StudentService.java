package com.example.block5_crud_validation.Application.Student.StudentService;

import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.Input.CreateStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut.StudentOutputDto;

import java.util.List;

public interface StudentService {
    Boolean save(CreateStudentDto createStudentDto);
    UpdateStudentDto updateStudent(UpdateStudentDto updateStudentDto);
    Boolean delete(int id);
    StudentOutputDto findStudentById(int id, String type);
    List<StudentOutputDto> findAll();
    Boolean isAnyStudentAssociatedWithPersonId(int person_id);
}
