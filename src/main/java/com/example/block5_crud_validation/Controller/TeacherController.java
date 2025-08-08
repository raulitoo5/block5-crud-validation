package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Teacher.Input.CreateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Input.UpdateTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.TeacherOutputDto;
import com.example.block5_crud_validation.Service.TeacherService.TeacherService;
import com.example.block5_crud_validation.Service.TeacherService.TeacherServiceImpl;
import org.apache.coyote.Response;
import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherServiceImpl teacherService;

    @PostMapping
    ResponseEntity<Boolean> save(@RequestBody CreateTeacherDto createTeacherDto){
        if( teacherService.save(createTeacherDto))
            return ResponseEntity.ok(true);
        else
            return ResponseEntity.ok(false);
    }

    @PutMapping
    ResponseEntity<UpdateTeacherDto> updateTeacher(@RequestBody UpdateTeacherDto updateTeacherDto){
        try{
            UpdateTeacherDto updateTeacherDto1 = teacherService.updateTeacher(updateTeacherDto);
            return ResponseEntity.ok(updateTeacherDto1);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        boolean deleted = teacherService.delete(id);

        if(deleted)
            return ResponseEntity.ok(true);
        else
            return ResponseEntity.notFound().build();
    }

    @GetMapping("/teacher/{id}")
    ResponseEntity<TeacherOutputDto> findById(@PathVariable int id, @RequestParam String outputType){
        try{
            TeacherOutputDto teacherDto = teacherService.findTeacherById(id, outputType);
            return ResponseEntity.ok(teacherDto);
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }
}
