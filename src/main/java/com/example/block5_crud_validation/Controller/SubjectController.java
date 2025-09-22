package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Service.SubjectService.SubjectServiceImpl;
import com.example.block5_crud_validation.Utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constants.ENDPOINT_SUBJECT_BASE)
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
    @PutMapping(Constants.ENDPOINT_SUBJECT_UPDATE)
    ResponseEntity<UpdateSubjectDto> updateSubject(@RequestBody UpdateSubjectDto updateSubjectDto, @PathVariable Long id){
        UpdateSubjectDto updateDtoResult = subjectService.updateSubject(updateSubjectDto, id);
        return ResponseEntity.ok(updateDtoResult);
    }

    //CHECKED. It works correctly
    @DeleteMapping(Constants.ENDPOINT_SUBJECT_DELETE_BY_ID)
    ResponseEntity<Boolean> deleteById(@PathVariable Long id){
        return ResponseEntity.ok(subjectService.delete(id));
    }

    // CHECKED. It works correctly
    @GetMapping(Constants.ENDPOINT_SUBJECT_FIND_BY_ID)
    ResponseEntity<SubjectOutputDto> findSubjectById(@PathVariable Long id, @RequestParam(required = false) String outputType){
        SubjectOutputDto subjectDto = subjectService.findSubjectById(id, outputType);
        return ResponseEntity.ok(subjectDto);
    }

    // CHECKED. It works correctly
    @PatchMapping(Constants.ENDPOINT_SUBJECT_ASSIGN_SUBJECTS)
    ResponseEntity<Boolean> assignSubjectsToStudent(@PathVariable Long idStudent, @RequestBody List<CreateSubjectDto> subjects){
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
    @DeleteMapping(Constants.ENDPOINT_DELETE_SUBJECTS_FROM_STUDENT)
    ResponseEntity<Boolean> deleteSubjectsFromStudent(@RequestBody List<SimpleOutputSubjectDto> subjects, @PathVariable Long idStudent){
        return ResponseEntity.ok(subjectService.deleteSubjectsFromStudent(subjects, idStudent));
    }

    // CHECKED. It works correctly
    @GetMapping(Constants.ENDPOINT_FIND_ALL_BY_STUDENT_ID)
    ResponseEntity<List<SimpleOutputSubjectDto>> findAllSubjectsByStudentId(@PathVariable Long idStudent){
        List<SimpleOutputSubjectDto> simpleOutputSubjectDtoList = subjectService.getAllSubjectsByStudentId(idStudent);
        return ResponseEntity.ok(simpleOutputSubjectDtoList);
    }
}
