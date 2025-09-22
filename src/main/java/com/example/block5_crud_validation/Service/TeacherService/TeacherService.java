package com.example.block5_crud_validation.Service.TeacherService;

import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

public interface TeacherService {
    Boolean save(CreateTeacherDto createTeacherDto);
    UpdateTeacherDto updateTeacher(UpdateTeacherDto updateTeacherDto, Long id);
    Boolean delete(Long id);
    TeacherOutputDto findTeacherById(Long id, String outputType);
    List<TeacherOutputDto> findAll();
    Boolean isAnyPersonAssociateWithId (Long id);
}
