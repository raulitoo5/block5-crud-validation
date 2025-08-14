package com.example.block5_crud_validation.Infraestructure.Subject.Controller;

import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Application.Subject.SubjectService.SubjectServiceImpl;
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

    // CHECKED. It works correctly
    @PatchMapping("/assignSubjects/{idStudent}")
    ResponseEntity<Boolean> assignSubjectsToStudent(@PathVariable int idStudent, @RequestBody List<CreateSubjectDto> subjects){
        subjectService.assignSubjectsToStudent(subjects, idStudent);
        return ResponseEntity.ok(true);
    }

    /**
     * This method deletes the subjects given as arguments of the student
     * @param subjects
     * @param idStudent
     * @return
     */

    // CHECKED. It works correctly
    @DeleteMapping("delete-subjects/{idStudent}")
    ResponseEntity<Boolean> deleteSubjectsFromStudent(@RequestBody List<SimpleOutputSubjectDto> subjects, @PathVariable int idStudent){
        return ResponseEntity.ok(subjectService.deleteSubjectsFromStudent(subjects, idStudent));
    }

    // CHECKED. It works correctly
    @GetMapping("/{idStudent}")
    ResponseEntity<List<SimpleOutputSubjectDto>> findAllSubjectsByStudentId(@PathVariable int idStudent){
        List<SimpleOutputSubjectDto> simpleOutputSubjectDtoList = subjectService.getAllSubjectsByStudentId(idStudent);
        return ResponseEntity.ok(simpleOutputSubjectDtoList);
    }
}
