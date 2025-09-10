package com.example.block5_crud_validation.Controller;
import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constans.ENDPOINT_STUDENT_BASE)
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
    @PutMapping(Constans.ENDPOINT_STUDENT_UPDATE)
    ResponseEntity<UpdateStudentDto> modifyStudent(@RequestBody UpdateStudentDto updateStudentDto){
        UpdateStudentDto studentDto = studentService.updateStudent(updateStudentDto);
        return ResponseEntity.ok(studentDto);
    }

    //CHECKED. It works correctly
    @DeleteMapping(Constans.ENDPOINT_STUDENT_DELETEBYID)
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        boolean deleted = studentService.delete(id);
        return ResponseEntity.ok(deleted);
    }

    // CHECKED. It works correctly
    @GetMapping(Constans.ENDPOINT_STUDENT_GETBYID)
    ResponseEntity<StudentOutputDto> findById(@PathVariable int id, @RequestParam(required = false) String outputType){
        StudentOutputDto studentDto = studentService.findStudentById(id, outputType);
        return ResponseEntity.ok(studentDto);
    }
}
