package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Service.TeacherService.TeacherServiceImpl;
import com.example.block5_crud_validation.Utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constants.ENDPOINT_TEACHER_BASE)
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
    ResponseEntity<UpdateTeacherDto> updateTeacher(@RequestBody UpdateTeacherDto updateTeacherDto, Long id){
        UpdateTeacherDto updateTeacherDto1 = teacherService.updateTeacher(updateTeacherDto, id);
        return ResponseEntity.ok(updateTeacherDto1);
    }

    // CHECKED. It works correctly
    @DeleteMapping(Constants.ENDPOINT_DELETE_BY_ID)
    ResponseEntity<Boolean> deleteById(@PathVariable Long id){
        boolean deleted = teacherService.delete(id);
        return ResponseEntity.ok(true);
    }

    // CHECKED. It works correctly
    @GetMapping("/teacher/{id}")
    ResponseEntity<TeacherOutputDto> findById(@PathVariable Long id, @RequestParam String outputType){
        TeacherOutputDto teacherDto = teacherService.findTeacherById(id, outputType);
        return ResponseEntity.ok(teacherDto);
    }
}
