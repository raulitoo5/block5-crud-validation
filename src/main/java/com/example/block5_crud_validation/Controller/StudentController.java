package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.FullOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentServiceImpl studentService;

    @PostMapping
    ResponseEntity<Boolean> save(@RequestBody CreateStudentDto createStudentDto){
        if(studentService.save(createStudentDto))
            return ResponseEntity.ok(true);
        else
            return ResponseEntity.ok(false);
    }

    @PutMapping
    ResponseEntity<UpdateStudentDto> modifyStudent(UpdateStudentDto updateStudentDto){
        UpdateStudentDto studentDto = studentService.updateStudent(updateStudentDto);
        return ResponseEntity.ok(studentDto);
    }

    @DeleteMapping("/id")
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        boolean deleted = studentService.delete(id);
        return ResponseEntity.ok(deleted);
    }

    @GetMapping("/id")
    ResponseEntity<StudentOutputDto> findById(@PathVariable int id, @RequestParam(required = false) String outputType){

        StudentOutputDto studentDto = studentService.findStudentById(id, outputType);

        if(!studentDto.equals(null))
            return ResponseEntity.ok(studentDto);
        else
            return ResponseEntity.notFound().build();
    }
}
