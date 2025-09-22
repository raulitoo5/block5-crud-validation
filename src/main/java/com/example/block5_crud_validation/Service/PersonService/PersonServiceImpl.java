package com.example.block5_crud_validation.Service.PersonService;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Utils.Messages;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonMapper personMapper;

    @Override
    @Transactional
    public Boolean save(CreatePersonDto createPersonDto) throws Exception {
        try{
            LocalDate createdDate = LocalDate.now();
            boolean isActive = true;

            Person person = personMapper.toEntity(createPersonDto);
            person.setActive(isActive);
            person.setCreatedDate(createdDate);
            person.setTerminationDate(null);

            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    @Transactional
    public SimpleOutputPersonDto modifyPerson(UpdatePersonDto updatePersonDto, Long id) throws EntityNotFoundException {

        Person personAux = personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PERSON_NOT_FOUND));

        personAux.setUsername(
                (updatePersonDto.getUsername() != null) ? updatePersonDto.getUsername() : personAux.getUsername()
        );

        personAux.setPassword(
                (updatePersonDto.getPassword() != null) ? updatePersonDto.getPassword() : personAux.getPassword()
        );

        personAux.setCompanyEmail(
                (updatePersonDto.getCompanyEmail() != null) ? updatePersonDto.getCompanyEmail() : personAux.getCompanyEmail()
        );
        personAux.setName(
                (updatePersonDto.getName() != null) ? updatePersonDto.getName() : personAux.getName()
        );

        personAux.setSurname(
                (updatePersonDto.getSurname() != null) ? updatePersonDto.getSurname() : personAux.getSurname()
        );

        personAux.setCity(
                (updatePersonDto.getCity() != null) ? updatePersonDto.getCity() : personAux.getCity()
        );

        personAux.setImageUrl(
                (updatePersonDto.getImageUrl() != null) ? updatePersonDto.getImageUrl() : personAux.getImageUrl()
        );

        return personMapper.toSimpleOutputPersonDto(personAux);
    }

    @Override
    @Transactional
    public Boolean deletePerson(Long id) throws EntityNotFoundException, AssignedConstraintViolationException, Exception {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PERSON_NOT_FOUND));

        if(person.getStudent() != null){
            throw new AssignedConstraintViolationException(Messages.PERSON_CANNOT_DELETED_STUDENT_ASSOCIATED);
        }

        if(person.getTeacher() != null){
            throw new AssignedConstraintViolationException(Messages.PERSON_CANNOT_DELETED_TEACHER_ASSOCIATED);
        }

        try{
            personRepository.deleteById(id);
            return true;
        } catch (Exception e){
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Optional<SimpleOutputPersonDto> getPersonById(Long id) throws EntityNotFoundException{
        Optional<Person> person = personRepository.findById(id);

        if(person.isEmpty())
            throw new EntityNotFoundException(Messages.PERSON_NOT_FOUND);

        return person.map(personMapper::toSimpleOutputPersonDto);
    }

    @Override
    public SimpleOutputPersonDto getPersonByName(String name) throws EntityNotFoundException{
        Person person = personRepository.findFirstByName(name)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PERSON_NOT_FOUND));

        return personMapper.toSimpleOutputPersonDto(person);

    }

    @Override
    public List<SimpleOutputPersonDto> getAllPersons() throws EntityNotFoundException {
        List<Person> persons = personRepository.findAll();

        if(persons.isEmpty())
            throw new EntityNotFoundException(Messages.NO_PERSON_FOUND);

        return persons
                .stream()
                .map(p -> personMapper.toSimpleOutputPersonDto(p))
                .toList();
    }
}
