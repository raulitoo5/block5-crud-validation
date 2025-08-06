package com.example.block5_crud_validation.Service.SubjectService;

import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Entity.Subject;
import com.example.block5_crud_validation.Exception.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.SubjectMapper;
import com.example.block5_crud_validation.Repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class SubjectServiceImpl {

    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private SubjectMapper subjectMapper;

    public Boolean save(CreateSubjectDto createSubjectDto){
        Subject subject = subjectMapper.toEntity(createSubjectDto);

        Subject s = subjectRepository.save(subject);

        if(s.getId() != null)
            return true;
        else
            return false;
    }

    public UpdateSubjectDto updateSubject(UpdateSubjectDto updateSubjectDto){
        Subject updateSubject = subjectMapper.toEntity(updateSubjectDto);
        if (updateSubjectDto.getId() == null) {
            throw new IllegalArgumentException("Subject id must not be null for update");
        }

        // I find the subject to checkt it exist
        Subject existingSubject = subjectRepository.findById(updateSubjectDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Subject not found with id " + updateSubjectDto.getId()));

        return subjectMapper.SubjectToUpdateSubjectDto(subjectRepository.save(existingSubject));
    }

    public Boolean delete(int id){
        if(!subjectRepository.existsById(id)){
            return false;
        }

        subjectRepository.deleteById(id);
        return true;
    }

    public SubjectOutputDto findSubjectById(int id, String type){
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subject with id " + id + " not found"));

        if(type == "full"){
            return subjectMapper.SubjectToFullOutputSubjectDto(subject);
        }
        return subjectMapper.SubjectToSimpleOutputSubjectDto(subject);
    }
}
