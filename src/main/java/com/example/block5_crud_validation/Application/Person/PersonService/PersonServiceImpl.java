package com.example.block5_crud_validation.Application.Person.PersonService;

import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Input.CreatePersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Application.Person.Mapper.PersonMapper;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.PersonRepositoryJpa;
import com.example.block5_crud_validation.Application.Student.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Application.Teacher.TeacherService.TeacherServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepositoryJpa personRepositoryJpa;
    @Autowired
    private PersonMapper personMapper;
    @Autowired
    private StudentServiceImpl studentService;
    @Autowired
    private TeacherServiceImpl teacherService;

    @Override
    public Boolean save(CreatePersonDto createPersonDto) {
        try{
            LocalDate createdDate = LocalDate.now();
            boolean isActive = true;

            PersonJpa personJpa = personMapper.toEntity(createPersonDto);
            personJpa.setActive(isActive);
            personJpa.setCreatedDate(createdDate);
            personJpa.setTerminationDate(null);

            personRepositoryJpa.save(personJpa);

            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public PersonJpa modifyPerson(UpdatePersonDto updatePersonDto) {
        PersonJpa personJpa = personMapper.toEntity(updatePersonDto);

        if (personJpa.getId() == null) {
            return null;
        }

        Optional<PersonJpa> personAux = personRepositoryJpa.findById(personJpa.getId());

        if (personAux.isEmpty()) {
            return null;
        }

        // These checks are not necessary. I added them because I didn’t know
        // the difference between PUT and PATCH at that time.
        // When using PUT, the entire object must be provided, so it's assumed to be complete.


//        if (person.getUsername() != null && !person.getUsername().isBlank()) {
//            existingPerson.setUsername(person.getUsername());
//        }
//
//        if (person.getPassword() != null && !person.getPassword().isBlank()) {
//            existingPerson.setPassword(person.getPassword());
//        }
//
//        if (person.getName() != null && !person.getName().isBlank()) {
//            existingPerson.setName(person.getName());
//        }
//
//        if (person.getSurname() != null && !person.getSurname().isBlank()) {
//            existingPerson.setSurname(person.getSurname());
//        }
//
//        if (person.getCity() != null && !person.getCity().isBlank()) {
//            existingPerson.setCity(person.getCity());
//        }
//
//        if (person.getImageUrl() != null && !person.getImageUrl().isBlank()) {
//            existingPerson.setImageUrl(person.getImageUrl());
//        }
        return personRepositoryJpa.save(personJpa);
    }

    @Override
    public Boolean deletePerson(int id) {
        Optional<PersonJpa> person = personRepositoryJpa.findById(id);

        if(person.isEmpty()){
            throw new EntityNotFoundException("Person not found");
        }

        if(person.get().getStudentJpa() != null){
            throw new AssignedConstraintViolationException("Person could not be deleted because there is one Student associated");
        }

        if(person.get().getTeacherJpa() != null){
            throw new AssignedConstraintViolationException("Person could not be deleted because there is one Teacher associated");
        }

        try{
            personRepositoryJpa.deleteById(id);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public Optional<SimpleOutputPersonDto> getPersonById(int id) {
        Optional<PersonJpa> person = personRepositoryJpa.findById(id);

        if(person.isEmpty()){
            throw new EntityNotFoundException("Person not found");
        } else{
            return person.map(personMapper::toSimpleOutputPersonDto);
        }
    }

    @Override
    public SimpleOutputPersonDto getPersonByName(String name) {
        PersonJpa personJpa = personRepositoryJpa.findFirstByName(name);

        if(personJpa.equals(null)){
            throw new EntityNotFoundException("Person not found");
        }else{
            return personMapper.toSimpleOutputPersonDto(personJpa);
        }
    }

    @Override
    public List<SimpleOutputPersonDto> getAllPersons() {
        List<PersonJpa> personJpas = personRepositoryJpa.findAll();

        if(personJpas.isEmpty())
            throw new EntityNotFoundException("There is no persons");
        else
            return personJpas
                    .stream()
                    .map(p -> personMapper.toSimpleOutputPersonDto(p))
                    .toList();
    }
}
