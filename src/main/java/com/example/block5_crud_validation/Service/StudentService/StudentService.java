package com.example.block5_crud_validation.Service.StudentService;

import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Entity.Student;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    Boolean save(CreateStudentDto createStudentDto);
    UpdateStudentDto updateStudent(UpdateStudentDto updateStudentDto, Long id);
    Boolean delete(Long id);
    StudentOutputDto findStudentById(Long id, String type);
    List<StudentOutputDto> findAll();
    Boolean isAnyStudentAssociatedWithPersonId(Long person_id);
}
