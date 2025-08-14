package com.example.block5_crud_validation.Infraestructure.Student.Controller;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.Input.CreateStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Application.Student.StudentService.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentServiceImpl studentService;

    //CHECKED. It works correctly
    @PostMapping
    ResponseEntity<Boolean> save(@RequestBody CreateStudentDto createStudentDto){
        studentService.save(createStudentDto);
        return ResponseEntity.ok(true);
    }

    //CHECKED. It works correctly
    @PutMapping("/update")
    ResponseEntity<UpdateStudentDto> modifyStudent(@RequestBody UpdateStudentDto updateStudentDto){
        UpdateStudentDto studentDto = studentService.updateStudent(updateStudentDto);
        return ResponseEntity.ok(studentDto);
    }

    //CHECKED. It works correctly
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        boolean deleted = studentService.delete(id);
        return ResponseEntity.ok(deleted);
    }

    // CHECKED. It works correctly
    @GetMapping("/{id}")
    ResponseEntity<StudentOutputDto> findById(@PathVariable int id, @RequestParam(required = false) String outputType){
        StudentOutputDto studentDto = studentService.findStudentById(id, outputType);
        return ResponseEntity.ok(studentDto);
    }
}
