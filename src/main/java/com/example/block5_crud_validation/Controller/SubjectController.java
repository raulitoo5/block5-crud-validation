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

    @GetMapping("/teacher/{id}")
    ResponseEntity<SubjectOutputDto> findTeacherById(@PathVariable int id, @RequestParam(required = false) String type){
        try{
            SubjectOutputDto subjectDto = subjectService.findSubjectById(id, type);
            return ResponseEntity.ok(subjectDto);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }
}
