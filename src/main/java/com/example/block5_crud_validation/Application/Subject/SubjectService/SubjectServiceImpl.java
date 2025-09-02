package com.example.block5_crud_validation.Application.Subject.SubjectService;

import com.example.block5_crud_validation.Infraestructure.Student.Jpa.Student.StudentJpa;
import com.example.block5_crud_validation.Infraestructure.Student.Controller.Dto.OutPut.FullOutPutStudentDto;
import com.example.block5_crud_validation.Infraestructure.Student.Jpa.StudentRepositoryJpa;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.FullOutputSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Infraestructure.Subject.Jpa.Subject.SubjectJpa;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Application.Student.Mapper.StudentMapper;
import com.example.block5_crud_validation.Application.Subject.Mapper.SubjectMapper;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.PersonRepositoryJpa;
import com.example.block5_crud_validation.Application.Student.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Infraestructure.Subject.Jpa.SubjectRepositoryJpa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class SubjectServiceImpl implements SubjectService{

    @Autowired
    private SubjectRepositoryJpa subjectRepository;
    @Autowired
    private SubjectMapper subjectMapper;
    @Autowired
    private StudentServiceImpl studentService;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private StudentRepositoryJpa studentRepository;
    @Autowired
    private PersonRepositoryJpa personRepositoryJpa;

    public Boolean save(CreateSubjectDto createSubjectDto){
        SubjectJpa subjectJpa = subjectMapper.toEntity(createSubjectDto);

        SubjectJpa s = subjectRepository.save(subjectJpa);

        if(s.getId() != null)
            return true;
        else
            return false;
    }

    public UpdateSubjectDto updateSubject(UpdateSubjectDto updateSubjectDto){

        SubjectJpa updateSubjectJpa = subjectMapper.toEntity(updateSubjectDto);

        if (updateSubjectJpa.getId() == null) {
            throw new IllegalArgumentException("Subject id must not be null for update");
        }

        // I find the subject to checkt it exist
        SubjectJpa existingSubjectJpa = subjectRepository.findById(updateSubjectDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Subject not found with id " + updateSubjectDto.getId()));

        return subjectMapper.SubjectToUpdateSubjectDto(subjectRepository.save(updateSubjectJpa));
    }

    public Boolean delete(int id){
        if(!subjectRepository.existsById(id)){
            throw new EntityNotFoundException("Not found subject with this id");
        }

        SubjectJpa subjectJpa = subjectMapper.toEntity((FullOutputSubjectDto) findSubjectById(id, "full"));

        List<StudentJpa> studentJpas = subjectJpa.getStudentsJpa();
        // I do this because there is a constraint: we can't delete a subject if it
        // is associated with at least one student.

//        if(!students.isEmpty()){
//            throw new DeletionConstraintViolationException("Subject can´t be deleted because it has students associated");
//        }

//        if(!students.isEmpty()){
//            for(Student student : subject.getStudents()){
//                List<SimpleOutputSubjectDto> subjecstStudent = getAllSubjectsByStudentId(student.getId());
//                subjecstStudent.remove(subject);
//                student.setSubjects(subjecstStudent.stream().map(subjectMapper::toEntity).toList());
//                studentRepository.save(student);
//            }
//            subject.getStudents().clear();
//        }
//
//        subjectRepository.save(subject);

        subjectRepository.deleteById(id);
        return true;
    }

    public SubjectOutputDto findSubjectById(int id, String outputType){
        SubjectJpa subjectJpa = subjectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subject with id " + id + " not found"));

        if(outputType == "full"){
            return subjectMapper.SubjectToFullOutputSubjectDto(subjectJpa);
        }

        return subjectMapper.SubjectToSimpleOutputSubjectDto(subjectJpa);
    }

    /**
     * This method assigns a list of subject to a student
     * @param subjects
     * @param idStudent
     * @return
     */
    @Override
    public Boolean assignSubjectsToStudent(List<CreateSubjectDto> subjects, int idStudent) {
        boolean assigned = false;
        //First we have to retrieve the student

        StudentJpa studentJpa = studentRepository.findById(idStudent)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        List<SubjectJpa> subjectsDataBase = new ArrayList<>();
        // Check if the subjects given as arguments exists
        for(CreateSubjectDto subject : subjects){
            // I need to create getSubjectByName method
            if(getSubjectByName(subject.getSubject()) == null){
                throw new EntityNotFoundException("Subject not found");
            }else{
                SubjectJpa subj = subjectRepository.findFirstBySubject(subject.getSubject());

                if(subj == null)
                    throw new EntityNotFoundException("Subject not found");

                subjectsDataBase.add(subj);
            }
        }
        System.out.println("Las subjects en el student son antes : " + studentJpa.getSubjectsJpa());

        studentJpa.setSubjectsJpa(subjectsDataBase);
        System.out.println("El array de subjectes es:  " + subjectsDataBase);
        System.out.println("Las subjects en el student son : " + studentJpa.getSubjectsJpa());

        studentRepository.save(studentJpa);

//        if(!subjectList.isEmpty())
//            assigned = true;

        assigned = !subjectsDataBase.isEmpty();

        return assigned;
    }

    @Override
    public Boolean deleteSubjectsFromStudent(List<SimpleOutputSubjectDto> subjects, int idStudent){
        boolean deleted = false;
        //First we have to retrieve the student
        Optional<StudentJpa> studentOptional = studentRepository.findById(idStudent);

        if (studentOptional.isEmpty()) {
            throw new EntityNotFoundException("Student not found");
        }
        StudentJpa studentJpa = studentOptional.get();

        List<SubjectJpa> subjects2 = subjects.stream().map(subjectMapper::toEntity).toList();

        // In the equals method, we compare by subject name instead of ID because the subject ID is not exposed to the user.
        // This ensures comparison can be made using the subject's visible name.
        deleted = studentJpa.getSubjectsJpa()
                .removeIf(s -> subjects2.stream()
                        .anyMatch(s2 -> Objects.equals(s.getSubject(), s2.getSubject())));

        studentRepository.save(studentJpa);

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
