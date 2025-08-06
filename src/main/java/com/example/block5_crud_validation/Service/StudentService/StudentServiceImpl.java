package com.example.block5_crud_validation.Service.StudentService;

import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Student.Input.CreateStudentDto;
import com.example.block5_crud_validation.Dto.Student.Input.UpdateStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.SimpleOutPutStudentDto;
import com.example.block5_crud_validation.Dto.Student.OutPut.StudentOutputDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Mapper.StudentMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Repository.StudentRepository;
import com.example.block5_crud_validation.Repository.TeacherRepository;
import com.example.block5_crud_validation.Service.PersonService.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    StudentRepository studentRepository;
    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    PersonService personService;
    @Autowired
    private PersonMapper personMapper;
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public Boolean save(CreateStudentDto createStudentDto) {
        // We need to retrieve the associated Person. Now we have the person_id, and we should
        // use the method to get this person and check that it is a valid one.

        Student student = studentMapper.toEntity(createStudentDto);

        Optional<Person> optionalPerson = personService.getPersonById(createStudentDto.getPerson_id()).map(personMapper::toEntity);
//          Teacher teacher = teacher.service....
        if(optionalPerson.isPresent())
            student.setPerson(optionalPerson.get());
        else
            return false;

//      student.setTeacher(teacher);
        studentRepository.save(student);
        return true;
    }

    @Override
    public UpdateStudentDto updateStudent(UpdateStudentDto updateStudentDto) {

        Student student = studentMapper.toEntity(updateStudentDto);

        if((Integer) updateStudentDto.getId() != null) {
            // First we have to check it student exists
            studentRepository.findById(updateStudentDto.getId()).
                    orElseThrow(() -> new EntityNotFoundException("Student with id " + updateStudentDto.getId() + "not found"));
        }

        if((Integer) updateStudentDto.getPerson_id() != null) {
            // Check if person id is associate to a person
            Person person = personRepository.findById(updateStudentDto.getPerson_id())
                    .orElseThrow(() -> new EntityNotFoundException("Person with id " + updateStudentDto.getPerson_id() + "not found"));

            student.setPerson(person);
        }

        if((Integer) updateStudentDto.getTeacher_id() != null) {
            Teacher teacher = teacherRepository.findById(updateStudentDto.getTeacher_id())
                    .orElseThrow(() -> new EntityNotFoundException("Teacher with id " + updateStudentDto.getTeacher_id() + " not found"));

            student.setTeacher(teacher);
        }


        return studentMapper.StudentToUpdateStudentDto(studentRepository.save(student));
    }

    @Override
    public Boolean delete(int id) {
        if(!studentRepository.existsById(id)){
        // If no student exists with this ID, it is not possible to delete.
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    @Override
    public StudentOutputDto findStudentById(int id, String type) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id " + id + " not found"));

        if(type == "simple")
            return studentMapper.StudentToSimpleOutputStudentDto(student);
        else if (type == "full")
            return studentMapper.StudentToFullOutputStudentDto(student);

        return null;
    }

}
