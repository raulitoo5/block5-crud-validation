package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Service.SubjectService.SubjectServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    SubjectServiceImpl subjectService;

    // CHECKED. It works correctly
    @PostMapping
    ResponseEntity<Boolean> save(@RequestBody CreateSubjectDto createSubjectDto){
        subjectService.save(createSubjectDto);
        return ResponseEntity.ok(true);

    }

    //CHECKED. It works correctly
    @PutMapping("/update")
    ResponseEntity<UpdateSubjectDto> updateSubject(@RequestBody UpdateSubjectDto updateSubjectDto){
        System.out.println("el update dto es: " + updateSubjectDto);
        UpdateSubjectDto updateDtoResult = subjectService.updateSubject(updateSubjectDto);
        return ResponseEntity.ok(updateDtoResult);
    }

    //CHECKED. It works correctly
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        return ResponseEntity.ok(subjectService.delete(id));
    }

    // CHECKED. It works correctly
    @GetMapping("/subject/{id}")
    ResponseEntity<SubjectOutputDto> findSubjectById(@PathVariable int id, @RequestParam(required = false) String outputType){
        SubjectOutputDto subjectDto = subjectService.findSubjectById(id, outputType);
        return ResponseEntity.ok(subjectDto);
    }

    @PatchMapping("/assignSubjects/{idStudent}")
    ResponseEntity<Boolean> assignSubjectsToStudent(@PathVariable int idStudent, @RequestBody List<CreateSubjectDto> subjects){
        subjectService.assignSubjectsToStudent(subjects, idStudent);
        return ResponseEntity.ok(true);
    }


    @DeleteMapping("delete-subjects/{id}")
    ResponseEntity<Boolean> deleteSubjectsFromStudent(List<SimpleOutputSubjectDto> subjects, int idStudent){
        subjectService.deleteSubjectsFromStudent(subjects, idStudent);
        return ResponseEntity.ok(true);
    }

    // CHECKED. It works correctly
    @GetMapping("/{idStudent}")
    ResponseEntity<List<SimpleOutputSubjectDto>> findAllSubjectsByStudentId(@PathVariable int idStudent){
        List<SimpleOutputSubjectDto> simpleOutputSubjectDtoList = subjectService.getAllSubjectsByStudentId(idStudent);
        return ResponseEntity.ok(simpleOutputSubjectDtoList);
    }
}
