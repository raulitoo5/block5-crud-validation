package com.example.block5_crud_validation.Service.PersonService;

import com.example.block5_crud_validation.Dto.Person.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Person.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Service.TeacherService.TeacherServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonMapper personMapper;
    @Autowired
    private StudentServiceImpl studentService;
    @Autowired
    TeacherServiceImpl teacherService;

    @Override
    public Boolean save(CreatePersonDto createPersonDto) {
        try{
            LocalDate createdDate = LocalDate.now();
            boolean isActive = true;

            Person person = personMapper.toEntity(createPersonDto);
            person.setActive(isActive);
            person.setCreatedDate(createdDate);
            person.setTerminationDate(null);

            personRepository.save(person);

            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public Person modifyPerson(UpdatePersonDto updatePersonDto) {
        Person person = personMapper.toEntity(updatePersonDto);

        if (person.getId() == null) {
            return null;
        }

        Optional<Person> personAux = personRepository.findById(person.getId());

        if (personAux.isEmpty()) {
            return null;
        }

        // Usamos .get() porque ya comprobamos que el Optional no está vacío
        Person existingPerson = personAux.get();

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

        return personRepository.save(existingPerson);
    }

    @Override
    public Boolean deletePerson(int id) {
        try{
            if(studentService.isAnyPersonAssociateWithId(id) || teacherService.isAnyPersonAssociateWithId(id))
                return false;

            personRepository.deleteById(id);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public Optional<GetPersonDto> getPersonById(int id) {
        return personRepository.findById(id).map(personMapper::toGetDto);
    }

    @Override
    public GetPersonDto getPersonByName(String name) {
        return personMapper.toGetDto(personRepository.findPersonByName(name));
    }

    @Override
    public List<GetPersonDto> getAllPersons() {
        return personRepository.findAll()
                .stream()
                .map(p -> personMapper.toGetDto(p))
                .toList();
    }
}
