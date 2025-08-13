package com.example.block5_crud_validation.Service.SubjectService;

import com.example.block5_crud_validation.Dto.Student.OutPut.FullOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Subject.Input.CreateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Input.UpdateSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.FullOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SimpleOutputSubjectDto;
import com.example.block5_crud_validation.Dto.Subject.Output.SubjectOutputDto;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Subject;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.StudentMapper;
import com.example.block5_crud_validation.Mapper.SubjectMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.SubjectRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import com.sun.tools.jconsole.JConsoleContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SubjectServiceImpl implements SubjectService{

    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private SubjectMapper subjectMapper;
    @Autowired
    private StudentServiceImpl studentService;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private PersonRepository personRepository;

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

        if (updateSubject.getId() == null) {
            throw new IllegalArgumentException("Subject id must not be null for update");
        }

        // I find the subject to checkt it exist
        Subject existingSubject = subjectRepository.findById(updateSubjectDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Subject not found with id " + updateSubjectDto.getId()));

        return subjectMapper.SubjectToUpdateSubjectDto(subjectRepository.save(updateSubject));
    }

    public Boolean delete(int id){
        if(!subjectRepository.existsById(id)){
            throw new EntityNotFoundException("Not found subject with this id");
        }

        Subject subject = subjectMapper.toEntity((FullOutputSubjectDto) findSubjectById(id, "full"));

        List<Student> students = subject.getStudents();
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
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subject with id " + id + " not found"));

        if(outputType == "full"){
            return subjectMapper.SubjectToFullOutputSubjectDto(subject);
        }

        return subjectMapper.SubjectToSimpleOutputSubjectDto(subject);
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

        Student student = studentRepository.findById(idStudent)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        List<Subject> subjectsDataBase = new ArrayList<>();
        // Check if the subjects given as arguments exists
        for(CreateSubjectDto subject : subjects){
            // I need to create getSubjectByName method
            if(getSubjectByName(subject.getSubject()) == null){
                throw new EntityNotFoundException("Subject not found");
            }else{
                Subject subj = subjectRepository.findFirstBySubject(subject.getSubject());

                if(subj == null)
                    throw new EntityNotFoundException("Subject not found");

                subjectsDataBase.add(subj);
            }
        }
        System.out.println("Las subjects en el student son antes : " + student.getSubjects());

        student.setSubjects(subjectsDataBase);
        System.out.println("El array de subjectes es:  " + subjectsDataBase);
        System.out.println("Las subjects en el student son : " + student.getSubjects());

        studentRepository.save(student);

//        if(!subjectList.isEmpty())
//            assigned = true;

        assigned = !subjectsDataBase.isEmpty();

        return assigned;
    }

    @Override
    public Boolean deleteSubjectsFromStudent(List<SimpleOutputSubjectDto> subjects, int idStudent){
        boolean deleted = false;
        //First we have to retrieve the student
        Optional<Student> studentOptional = studentRepository.findById(idStudent);

        if (studentOptional.isEmpty()) {
            throw new EntityNotFoundException("Student not found");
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
