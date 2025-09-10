package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Service.TeacherService.TeacherServiceImpl;
import com.example.block5_crud_validation.Utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constans.ENDPOINT_TEACHER_BASE)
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
    @DeleteMapping(Constans.ENDPOINT_DELETE_BY_ID)
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        boolean deleted = teacherService.delete(id);
        return ResponseEntity.ok(true);
    }

    // CHECKED. It works correctly
    @GetMapping(Constans.ENDPOINT_GET_BY_ID)
    ResponseEntity<TeacherOutputDto> findById(@PathVariable int id, @RequestParam String outputType){
        TeacherOutputDto teacherDto = teacherService.findTeacherById(id, outputType);
        return ResponseEntity.ok(teacherDto);
    }
}
