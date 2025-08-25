package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Service.PersonService.PersonServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Date;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonUnitaryTest {

    @Mock
    private PersonRepository personRepository;

    @Mock
    private PersonMapper personMapper;

    @InjectMocks
    private PersonServiceImpl personService;

    private Person person;
    private CreatePersonDto createPersonDto;
    private UpdatePersonDto updatePersonDto;
    private SimpleOutputPersonDto simpleOutputPersonDto;

    @BeforeEach
    void setUp() {
        person = Person.builder()
                .id(1)
                .username("carlosM")
                .password("securePass123")
                .name("Carlos")
                .surname("Martínez")
                .companyEmail("carlos.martinez@empresa.com")
                .city("Valencia")
                .active(true)
                .createdDate(LocalDate.of(2025, 8, 21))
                .imageUrl("https://example.com/carlos.jpg")
                .terminationDate(null)
                .student(null)
                .teacher(null)
                .build();

        createPersonDto = new CreatePersonDto();
        createPersonDto.setUsername("usuario1");
        createPersonDto.setPassword("123456");
        createPersonDto.setName("Juan");
        createPersonDto.setSurname("Pérez");
        createPersonDto.setCompanyEmail("juan@empresa.com");
        createPersonDto.setCity("Madrid");
        createPersonDto.setActive(true);
        createPersonDto.setCreatedDate(Date.valueOf("2025-08-19"));

        updatePersonDto = new UpdatePersonDto();
        updatePersonDto.setId(1);
        updatePersonDto.setUsername("usuario1");
        updatePersonDto.setPassword("123456");
        updatePersonDto.setName("Juan");
        updatePersonDto.setSurname("Pérez");
        updatePersonDto.setCity("Madrid");

        simpleOutputPersonDto = new SimpleOutputPersonDto();
        simpleOutputPersonDto.setUsername(person.getUsername());
        simpleOutputPersonDto.setName(person.getName());
        simpleOutputPersonDto.setSurname(person.getSurname());
        simpleOutputPersonDto.setCompanyEmail(person.getCompanyEmail());
        simpleOutputPersonDto.setCity(person.getCity());
        simpleOutputPersonDto.setImageUrl(person.getImageUrl());
    }

    @Test
    @DisplayName("Save Person - Success")
    void savePersonTest() {
        when(personMapper.toEntity(createPersonDto)).thenReturn(person);
        when(personRepository.save(any(Person.class))).thenReturn(person);

        Boolean result = personService.save(createPersonDto);

        assertNotNull(result);
        assertTrue(result);
        verify(personRepository, times(1)).save(any(Person.class));
    }

    @Test
    @DisplayName("Modify Person - Success")
    void modifyPersonTest() {
        Optional<Person> personOptional = Optional.of(person);

        Person updatedPerson = Person.builder()
                .id(1)
                .username(updatePersonDto.getUsername())
                .password(updatePersonDto.getPassword())
                .name(updatePersonDto.getName())
                .surname(updatePersonDto.getSurname())
                .city(updatePersonDto.getCity())
                .companyEmail(person.getCompanyEmail())
                .active(person.isActive())
                .createdDate(person.getCreatedDate())
                .imageUrl(person.getImageUrl())
                .terminationDate(person.getTerminationDate())
                .student(null)
                .teacher(null)
                .build();

        when(personRepository.findById(1)).thenReturn(personOptional);
        when(personMapper.toEntity(updatePersonDto)).thenReturn(updatedPerson);
        when(personRepository.save(updatedPerson)).thenReturn(updatedPerson);

        Person result = personService.modifyPerson(updatePersonDto);

        assertEquals("usuario1", result.getUsername());
        assertEquals("Juan", result.getName());
        assertEquals("Madrid", result.getCity());

        verify(personMapper, times(1)).toEntity(updatePersonDto);
        verify(personRepository, times(1)).findById(1);
        verify(personRepository, times(1)).save(updatedPerson);
    }

    @Test
    @DisplayName("Delete Person - Success")
    void deletePersonTest() {
        Optional<Person> personOptional = Optional.of(person);

        when(personRepository.findById(1)).thenReturn(personOptional);
        doNothing().when(personRepository).deleteById(1);

        Boolean deleted = personService.deletePerson(1);

        assertTrue(deleted);
        verify(personRepository, times(1)).findById(1);
        verify(personRepository, times(1)).deleteById(1);
    }

    @Test
    @DisplayName("Get Person by ID - Success")
    void getPersonByIdTest() {
        Optional<Person> personOptional = Optional.of(person);

        when(personRepository.findById(1)).thenReturn(personOptional);
        when(personMapper.toSimpleOutputPersonDto(person)).thenReturn(simpleOutputPersonDto);

        Optional<SimpleOutputPersonDto> dto = personService.getPersonById(1);

        assertTrue(dto.isPresent());
        assertEquals("carlosM", dto.get().getUsername());
        verify(personRepository, times(1)).findById(1);
        verify(personMapper, times(1)).toSimpleOutputPersonDto(person);
    }

    @Test
    @DisplayName("Get Person by Name - Success")
    void getPersonByNameTest() {
        when(personRepository.findFirstByName("Carlos")).thenReturn(person);
        when(personMapper.toSimpleOutputPersonDto(person)).thenReturn(simpleOutputPersonDto);

        SimpleOutputPersonDto dto = personService.getPersonByName("Carlos");

        assertNotNull(dto);
        assertEquals("carlosM", dto.getUsername());
        verify(personRepository, times(1)).findFirstByName("Carlos");
        verify(personMapper, times(1)).toSimpleOutputPersonDto(person);
    }

    @Test
    @DisplayName("Get All Persons - Success")
    void getAllPersonsTest() {
        List<Person> persons = List.of(person);
        List<SimpleOutputPersonDto> dtoList = List.of(simpleOutputPersonDto);

        when(personRepository.findAll()).thenReturn(persons);
        when(personMapper.toSimpleOutputPersonDto(person)).thenReturn(simpleOutputPersonDto);

        List<SimpleOutputPersonDto> result = personService.getAllPersons();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(personRepository, times(1)).findAll();
        verify(personMapper, times(persons.size())).toSimpleOutputPersonDto(any(Person.class));
    }
}
