package com.example.block5_crud_validation.Infraestructure.Teacher.Controller;

import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Infraestructure.Teacher.Controller.Dto.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Application.Teacher.TeacherService.TeacherServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherServiceImpl teacherService;

    // CHECKED. It works correctly
    @PostMapping
    ResponseEntity<Boolean> save(@RequestBody CreateTeacherDto createTeacherDto){
        teacherService.save(createTeacherDto);
        return ResponseEntity.ok(true);
    }

    // CHECKED. It works correctly
    @PutMapping
    ResponseEntity<UpdateTeacherDto> updateTeacher(@RequestBody UpdateTeacherDto updateTeacherDto){
        UpdateTeacherDto updateTeacherDto1 = teacherService.updateTeacher(updateTeacherDto);
        return ResponseEntity.ok(updateTeacherDto1);
    }

    // CHECKED. It works correctly
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        boolean deleted = teacherService.delete(id);
        return ResponseEntity.ok(true);
    }

    // CHECKED. It works correctly
    @GetMapping("/teacher/{id}")
    ResponseEntity<TeacherOutputDto> findById(@PathVariable int id, @RequestParam String outputType){
        TeacherOutputDto teacherDto = teacherService.findTeacherById(id, outputType);
        return ResponseEntity.ok(teacherDto);
    }
}
