package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import org.springframework.web.bind.annotation.RequestBody;

public interface TeacherService {
    Boolean save(CreateTeacherDto createTeacherDto);
    UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto);
    Boolean delete(int id);
    SimpleOutPutStudentDto findTeacherById(int id);
}
