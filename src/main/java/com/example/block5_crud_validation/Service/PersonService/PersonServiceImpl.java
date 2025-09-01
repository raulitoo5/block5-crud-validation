package com.example.block5_crud_validation.Service.PersonService;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Service.StudentService.StudentServiceImpl;
import com.example.block5_crud_validation.Service.TeacherService.TeacherServiceImpl;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.SimpleErrors;

import java.time.LocalDate;
import java.util.*;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonMapper personMapper;
    @Autowired
    private StudentServiceImpl studentService;
    @Autowired
    private TeacherServiceImpl teacherService;
    @PersistenceContext
    private EntityManager entityManager;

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
        return personRepository.save(person);
    }

    @Override
    public Boolean deletePerson(int id) {
        Optional<Person> person = personRepository.findById(id);

        if(person.isEmpty()){
            throw new EntityNotFoundException("Person not found");
        }

        if(person.get().getStudent() != null){
            throw new AssignedConstraintViolationException("Person could not be deleted because there is one Student associated");
        }

        if(person.get().getTeacher() != null){
            throw new AssignedConstraintViolationException("Person could not be deleted because there is one Teacher associated");
        }

        try{
            personRepository.deleteById(id);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public Optional<SimpleOutputPersonDto> getPersonById(int id) {
        Optional<Person> person = personRepository.findById(id);

        if(person.isEmpty()){
            throw new EntityNotFoundException("Person not found");
        } else{
            return person.map(personMapper::toSimpleOutputPersonDto);
        }
    }

    @Override
    public SimpleOutputPersonDto getPersonByName(String name) {
        Person person = personRepository.findFirstByName(name);

        if(person.equals(null)){
            throw new EntityNotFoundException("Person not found");
        }else{
            return personMapper.toSimpleOutputPersonDto(person);
        }
    }

    @Override
    public List<SimpleOutputPersonDto> getAllPersons() {
        List<Person> persons = personRepository.findAll();

        if(persons.isEmpty())
            throw new EntityNotFoundException("There is no persons");
        else
            return persons
                    .stream()
                    .map(p -> personMapper.toSimpleOutputPersonDto(p))
                    .toList();
    }

    @Override
    public List<SimpleOutputPersonDto> findPersonByParam(HashMap<String, Object> data) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Person> query = cb.createQuery(Person.class);
        Root<Person> root = query.from(Person.class);

        List<Predicate> predicates = new ArrayList<>();

        data.forEach((field, value) -> {
            switch (field){
                case "username":
                    predicates.add(cb.equal(root.get(field),(String) value));
                    break;
                case "name":
                    predicates.add(cb.like(cb.lower(root.get(field)),"%" + ((String) value).toLowerCase() + "%"));
                    break;
                case "surname":
                    predicates.add(cb.like(cb.lower(root.get(field)),"%" + ((String) value).toLowerCase() + "%"));
                    break;
                case "createdDateFrom":
                    predicates.add(cb.greaterThanOrEqualTo(root.get("createdDate"), (LocalDate) value));
                    break;
                case "createdDateTo":
                    predicates.add(cb.lessThanOrEqualTo(root.get("terminationDate"),(LocalDate) value));
                    break;
            }
        });

        String orderBy = (String) data.get("orderBy");
        if("username".equalsIgnoreCase(orderBy)){
            query.orderBy(cb.asc(root.get("username")));
        } else if("name".equalsIgnoreCase(orderBy)){
            query.orderBy(cb.asc(root.get("name")));
        }

        query.select(root)
                .where(predicates.toArray(new Predicate[predicates.size()]));

        int page = (int) data.get("page");
        int size = (int) data.get("size");

        List<Person> persons = entityManager.createQuery(query)
                .setFirstResult(page*size)
                .setMaxResults(size)  // pages num
                .getResultList();

        return persons
                .stream().map(personMapper::toSimpleOutputPersonDto)
                .toList();
    }
}
