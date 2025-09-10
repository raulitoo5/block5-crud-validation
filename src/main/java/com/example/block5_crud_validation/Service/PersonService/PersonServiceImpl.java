package com.example.block5_crud_validation.Service.PersonService;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.UnprocessableEntityException;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Utils.Constans;
import com.example.block5_crud_validation.Utils.Messages;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonMapper personMapper;
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Boolean save(CreatePersonDto createPersonDto) throws Exception {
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
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Person modifyPerson(UpdatePersonDto updatePersonDto) {
        Person person = personMapper.toEntity(updatePersonDto);

        if (person.getId() == null) {
            throw new UnprocessableEntityException(Messages.PERSON_ID_CANNOT_BE_NULL);
        }

        personRepository.findById(person.getId())
                .orElseThrow(() -> new EntityNotFoundException(Messages.PERSON_ID_CANNOT_BE_NULL));

        return personRepository.save(person);
    }

    @Override
    public Boolean deletePerson(int id) throws Exception {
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
    public SimpleOutputPersonDto getPersonById(int id) {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PERSON_NOT_FOUND));

        return personMapper.toSimpleOutputPersonDto(person);
    }

    @Override
    public SimpleOutputPersonDto getPersonByName(String name) {
        Person person = personRepository.findFirstByName(name);

        return personMapper.toSimpleOutputPersonDto(person);
    }

    @Override
    public List<SimpleOutputPersonDto> getAllPersons() {
        List<Person> persons = personRepository.findAll();

        if(persons.isEmpty())
            throw new EntityNotFoundException(Messages.PERSON_NOT_FOUND);
        else
            return persons
                    .stream()
                    .map(p -> personMapper.toSimpleOutputPersonDto(p))
                    .toList();
    }

    @Override
    public List<SimpleOutputPersonDto> findPersonByParam(HashMap<String, Object> data) {
        // CriteriaBuilder is a JPA API that enables the creation of dynamic queries
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Person> query = cb.createQuery(Person.class);
        Root<Person> root = query.from(Person.class);

        List<Predicate> predicates = new ArrayList<>();

        // INTENTAR EVITAR ESTE TIPO DE ESTRUCTURAS IF-ELSE Y TODOS ESTOS
        data.forEach((field, value) -> {
            switch (field){
                case Constans.username:
                    predicates.add(cb.equal(root.get(field),(String) value));
                    break;
                case Constans.name:
                    predicates.add(cb.like(cb.lower(root.get(field)),"%" + ((String) value).toLowerCase() + "%"));
                    break;
                case Constans.surname:
                    predicates.add(cb.like(cb.lower(root.get(field)),"%" + ((String) value).toLowerCase() + "%"));
                    break;
                case Constans.createdDateForm:
                    predicates.add(cb.greaterThanOrEqualTo(root.get(Constans.createdDate), (LocalDate) value));
                    break;
                case Constans.createdDateTo:
                    predicates.add(cb.lessThanOrEqualTo(root.get(Constans.terminationDate),(LocalDate) value));
                    break;
            }
        });

        String orderBy = (String) data.get(Constans.orderBy);
        // equalsIgnoreCase compares two strings ignoring upper/lower case differences
        if(Constans.username.equalsIgnoreCase(orderBy)){
            query.orderBy(cb.asc(root.get(Constans.username)));
        } else if(Constans.name.equalsIgnoreCase(orderBy)){
            query.orderBy(cb.asc(root.get(Constans.name)));
        }

        // Build the SELECT query and apply all accumulated predicates as the WHERE conditions
        query.select(root)
                .where(predicates.toArray(new Predicate[predicates.size()]));

        int page = (int) data.get(Constans.page);
        int size = (int) data.get(Constans.size);

        List<Person> persons = entityManager.createQuery(query)
                .setFirstResult(page*size) // The first value shown
                .setMaxResults(size)  // pages num
                .getResultList();

        return persons
                .stream().map(personMapper::toSimpleOutputPersonDto)
                .toList();
    }
}
