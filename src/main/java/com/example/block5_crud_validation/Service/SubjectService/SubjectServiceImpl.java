package com.example.block5_crud_validation.Service.SubjectService;

import com.example.block5_crud_validation.Dto.Student.OutPut.FullOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.FullOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Subject;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.SubjectMapper;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.SubjectRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Utils.Constans;
import com.example.block5_crud_validation.Utils.Messages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class SubjectServiceImpl implements SubjectService{

    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private SubjectMapper subjectMapper;
    @Autowired
    private StudentServiceImpl studentService;
    @Autowired
    private StudentRepository studentRepository;


    public Boolean save(CreateSubjectDto createSubjectDto){
        Subject subject = subjectMapper.toEntity(createSubjectDto);

        Subject s = subjectRepository.save(subject);

        return s.getId() != null;
    }

    public UpdateSubjectDto updateSubject(UpdateSubjectDto updateSubjectDto){

        Subject updateSubject = subjectMapper.toEntity(updateSubjectDto);

        if (updateSubject.getId() == null) {
            throw new IllegalArgumentException(Messages.ERROR_SUBJECT_ID_NULL);
        }

        // I find the subject to checkt it exist
        subjectRepository.findById(updateSubjectDto.getId())
                .orElseThrow(() -> new EntityNotFoundException(String.format(Messages.ERROR_SUBJECT_NOT_FOUND_BY_ID, updateSubjectDto.getId())));

        return subjectMapper.SubjectToUpdateSubjectDto(subjectRepository.save(updateSubject));
    }

    public Boolean delete(int id){
        if(!subjectRepository.existsById(id)){
            throw new EntityNotFoundException(Messages.ERROR_SUBJECT_NOT_FOUND);
        }

        Subject subject = subjectMapper.toEntity((FullOutputSubjectDto) findSubjectById(id, "full"));

        List<Student> students = subject.getStudents();

        subjectRepository.deleteById(id);
        return true;
    }

    public SubjectOutputDto findSubjectById(int id, String outputType){
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format(Messages.ERROR_SUBJECT_NOT_FOUND, id)));

        if(outputType.equals(Constans.OUTPUT_TYPE_FULL)){
            return subjectMapper.SubjectToFullOutputSubjectDto(subject);
        }

        return subjectMapper.SubjectToSimpleOutputSubjectDto(subject);
    }

    @Override
    public Boolean assignSubjectsToStudent(List<CreateSubjectDto> subjects, int idStudent) {
        boolean assigned = false;

        //First we have to retrieve the student
        Student student = studentRepository.findById(idStudent)
                .orElseThrow(() -> new EntityNotFoundException(Messages.NOT_FOUND_STUDENT));

        List<Subject> subjectsDataBase = new ArrayList<>();
        // Check if the subjects given as arguments exists
        for(CreateSubjectDto subject : subjects){
            // I need to create getSubjectByName method
            if(getSubjectByName(subject.getSubject()) == null){
                throw new EntityNotFoundException(Messages.ERROR_SUBJECT_NOT_FOUND);
            }else{
                Subject subj = subjectRepository.findFirstBySubject(subject.getSubject());

                if(subj == null)
                    throw new EntityNotFoundException(Messages.ERROR_SUBJECT_NOT_FOUND);

                subjectsDataBase.add(subj);
            }
        }

        student.setSubjects(subjectsDataBase);

        studentRepository.save(student);

        assigned = !subjectsDataBase.isEmpty();

        return assigned;
    }

    @Override
    public Boolean deleteSubjectsFromStudent(List<SimpleOutputSubjectDto> subjects, int idStudent){
        boolean deleted = false;
        //First we have to retrieve the student
        Optional<Student> studentOptional = studentRepository.findById(idStudent);

        if (studentOptional.isEmpty()) {
            throw new EntityNotFoundException(Messages.NOT_FOUND_STUDENT);
        }
        Student student = studentOptional.get();

        List<Subject> subjects2 = subjects.stream().map(subjectMapper::toEntity).toList();

        // In the equals method, we compare by subject name instead of ID because the subject ID is not exposed to the user.
        // This ensures comparison can be made using the subject's visible name.
        deleted = student.getSubjects()
                .removeIf(s -> subjects2.stream()
                        .anyMatch(s2 -> Objects.equals(s.getSubject(), s2.getSubject())));

        studentRepository.save(student);

        return deleted;
    }

    // CHECKED. It works correctly
    @Override
    public List<SimpleOutputSubjectDto> getAllSubjectsByStudentId(int idStudent) {
        // First, we have to check if the student exists
        FullOutPutStudentDto studentDto = (FullOutPutStudentDto) studentService.findStudentById(idStudent, "full");

        return studentDto.getSubjectsDtos();
    }

    @Override
    public SubjectOutputDto getSubjectByName(String name) {
        return subjectMapper.SubjectToSubjectOutputDto(subjectRepository.findFirstBySubject(name));
    }
}
