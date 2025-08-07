package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Dto.Teacher.Output.SimpleOutputTeacherDto;
import com.example.block5_crud_validation.Service.SubjectService.SubjectService;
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

    @PostMapping
    ResponseEntity<Boolean> save(CreateSubjectDto createSubjectDto){
        if(subjectService.save(createSubjectDto))
            return ResponseEntity.ok(true);
        else
            return ResponseEntity.notFound().build();
    }

    @PutMapping("/update")
    ResponseEntity<UpdateSubjectDto> updateSubject(@RequestBody UpdateSubjectDto updateSubjectDto){
        try{
            UpdateSubjectDto updateDtoResult = subjectService.updateSubject(updateSubjectDto);
            return ResponseEntity.ok(updateDtoResult);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<Boolean> deleteById(@PathVariable int id){
        if(subjectService.delete(id))
            return ResponseEntity.ok(true);
        else
            return ResponseEntity.notFound().build();
    }

    @GetMapping("/subject/{id}")
    ResponseEntity<SubjectOutputDto> findSubjectById(@PathVariable int id, @RequestParam(required = false) String outputType){
        try{
            SubjectOutputDto subjectDto = subjectService.findSubjectById(id, outputType);
            return ResponseEntity.ok(subjectDto);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/assignSubjects/{id}")
    ResponseEntity<Boolean> assignSubjectsToStudent(@RequestBody List<SimpleOutputSubjectDto> subjects, @PathVariable int idStudent){

        try{
            subjectService.assignSubjectsToStudent(subjects, idStudent);
            return ResponseEntity.ok(true);
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("delete-subjects/{id}")
    ResponseEntity<Boolean> deleteSubjectsFromStudent(List<SimpleOutputSubjectDto> subjects, int idStudent){
        try{
            subjectService.deleteSubjectsFromStudent(subjects, idStudent);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    ResponseEntity<List<SimpleOutputSubjectDto>> findAllSubjectsByStudentId(@PathVariable int idStudent){
        try{
            List<SimpleOutputSubjectDto> simpleOutputSubjectDtoList = subjectService.getAllSubjectsByStudentId(idStudent);
            return ResponseEntity.ok(simpleOutputSubjectDtoList);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }
}
