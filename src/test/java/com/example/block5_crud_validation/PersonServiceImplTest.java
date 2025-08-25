package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Entity.Student;
import com.example.block5_crud_validation.Entity.Teacher;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Service.PersonService.PersonServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class PersonServiceImplTest {

    @Mock
    private PersonRepository personRepositoryMock;

    @Mock
    private PersonMapper personMapperMock;

    @InjectMocks
    private PersonServiceImpl personServiceMock;

    private Person person;
    private CreatePersonDto createPersonDto;
    private UpdatePersonDto updatePersonDto;
    private SimpleOutputPersonDto simpleOutputPersonDto;

    // This method is going to be executed before each test. It is like a restart of the data
    // For example, imagine
    @BeforeEach
    void setUp() {
        this.person = Person.builder()
                .id(1)
                .username("usuario1")
                .password("123456")
                .name("Juan")
                .surname("Pérez")
                .companyEmail("juan@empresa.com")
                .city("Madrid")
                .active(true)
                .createdDate(LocalDate.of(2025, 8, 19))
                .imageUrl("https://example.com/juan.jpg")
                .terminationDate(null)
                .student(null)
                .teacher(null)
                .build();

        this.createPersonDto = new CreatePersonDto();
        createPersonDto.setUsername("usuario1");
        createPersonDto.setPassword("123456");
        createPersonDto.setName("Juan");
        createPersonDto.setSurname("Pérez");
        createPersonDto.setCompanyEmail("juan@empresa.com");
        createPersonDto.setCity("Madrid");
        createPersonDto.setActive(true);
        createPersonDto.setCreatedDate(Date.valueOf("2025-08-19"));

        this.updatePersonDto = new UpdatePersonDto();
        updatePersonDto.setId(1);
        updatePersonDto.setUsername("usuario1");
        updatePersonDto.setPassword("123456");
        updatePersonDto.setName("Juan");
        updatePersonDto.setSurname("Pérez");
        updatePersonDto.setCity("Madrid");

        this.simpleOutputPersonDto = new SimpleOutputPersonDto();
        simpleOutputPersonDto.setUsername(person.getUsername());
        simpleOutputPersonDto.setName(person.getName());
        simpleOutputPersonDto.setSurname(person.getSurname());
        simpleOutputPersonDto.setCompanyEmail(person.getCompanyEmail());
        simpleOutputPersonDto.setCity(person.getCity());
        simpleOutputPersonDto.setImageUrl(person.getImageUrl());
    }

    @Test
    @DisplayName("Save Person - Success")
    void savePersonTest(){

        when(personMapperMock.toEntity(createPersonDto)).thenReturn(person);
        when(personRepositoryMock.save(Mockito.<Person>any())).thenReturn(person);

        boolean created = personServiceMock.save(createPersonDto);

        assertTrue(created);
        verify(personRepositoryMock, times(1)).save(person);
    }

    @Test
    @DisplayName("Save Person - Exception")
    void savePersonExceptionTest() {
        when(personMapperMock.toEntity(createPersonDto)).thenThrow(new RuntimeException());

        boolean created = personServiceMock.save(createPersonDto);

        assertFalse(created);
        verify(personRepositoryMock, never()).save(any());
    }

    @Test
    @DisplayName("Update person")
    void modifyPersonTest(){

        when(personMapperMock.toEntity(updatePersonDto)).thenReturn(person);
        when(personRepositoryMock.findById(1)).thenReturn(Optional.of(person));
        when(personRepositoryMock.save(person)).thenReturn(person);

        Person personAux = personServiceMock.modifyPerson(updatePersonDto);

        assertNotNull(personAux);
        assertEquals("usuario1", personAux.getUsername());
        assertEquals("123456", personAux.getPassword());
        assertEquals("Juan", personAux.getName());
        assertEquals("Pérez", personAux.getSurname());
        assertEquals("Madrid", personAux.getCity());

        verify(personMapperMock,times(1)).toEntity(updatePersonDto);
        verify(personRepositoryMock, times(1)).save(person);
        verify(personRepositoryMock, times(1)).findById(1);
    }

    @Test
    @DisplayName("Modify Person - ID null")
    void modifyPersonIdNullTest() {
        updatePersonDto.setId(null);
        when(personMapperMock.toEntity(updatePersonDto)).thenReturn(new Person());

        Person result = personServiceMock.modifyPerson(updatePersonDto);

        assertNull(result);
    }

    @Test
    @DisplayName("Modify Person - Not Found")
    void modifyPersonNotFoundTest() {
        when(personMapperMock.toEntity(updatePersonDto)).thenReturn(person);
        when(personRepositoryMock.findById(person.getId())).thenReturn(Optional.empty());

        Person result = personServiceMock.modifyPerson(updatePersonDto);

        assertNull(result);
    }

    @Test
    @DisplayName("Delete Person - Success")
    void deletePersonTest(){
        when(personRepositoryMock.findById(1)).thenReturn(Optional.of(person));
        doNothing().when(personRepositoryMock).deleteById(1);


        boolean deleted = personServiceMock.deletePerson(1);

        assertTrue(deleted);
        verify(personRepositoryMock, times(1)).findById(1);
        verify(personRepositoryMock, times(1)).deleteById(1);
    }

    @Test
    @DisplayName("Delete Person - Person Not Found")
    void deletePersonNotFoundTest() {
        when(personRepositoryMock.findById(2)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> personServiceMock.deletePerson(2));

        verify(personRepositoryMock, times(1)).findById(2);
        verify(personRepositoryMock, never()).deleteById(anyInt());
    }


    @Test
    @DisplayName("Delete Person - Person has Student")
    void deletePersonWithStudentTest() {
        person.setStudent(new Student()); // simula que tiene un estudiante
        when(personRepositoryMock.findById(1)).thenReturn(Optional.of(person));

        assertThrows(AssignedConstraintViolationException.class, () -> personServiceMock.deletePerson(1));

        verify(personRepositoryMock, times(1)).findById(1);
        verify(personRepositoryMock, never()).deleteById(anyInt());
    }

    @Test
    @DisplayName("Delete Person - Person has Teacher")
    void deletePersonWithTeacherTest() {
        person.setTeacher(new Teacher()); // simula que tiene un profesor
        when(personRepositoryMock.findById(1)).thenReturn(Optional.of(person));

        assertThrows(AssignedConstraintViolationException.class, () -> personServiceMock.deletePerson(1));

        verify(personRepositoryMock, times(1)).findById(1);
        verify(personRepositoryMock, never()).deleteById(anyInt());
    }

    @Test
    @DisplayName("Get Person by ID - Success")
    void getPersonByIdTest(){
        when(personRepositoryMock.findById(1)).thenReturn(Optional.of(person));
        when(personMapperMock.toSimpleOutputPersonDto(person)).thenReturn(simpleOutputPersonDto);

        Optional<SimpleOutputPersonDto> dto = personServiceMock.getPersonById(1);

        assertTrue(dto.isPresent());
        assertEquals("usuario1", dto.get().getUsername());
        assertEquals("Juan", dto.get().getName());
        assertEquals("Pérez", dto.get().getSurname());
        assertEquals("Madrid", dto.get().getCity());
        verify(personRepositoryMock, times(1)).findById(1);
        verify(personMapperMock, times(1)).toSimpleOutputPersonDto(person);
    }

    @Test
    @DisplayName("Get Person by ID - Not Found")
    void getPersonByIdNotFoundTest() {
        when(personRepositoryMock.findById(3)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> personServiceMock.getPersonById(3));

        verify(personRepositoryMock, times(1)).findById(3);
        verify(personMapperMock, never()).toSimpleOutputPersonDto(any());
    }

    @Test
    @DisplayName("Get Person by Name - Success")
    void getPersonByNameTest() {
        when(personRepositoryMock.findFirstByName("Juan")).thenReturn(person);
        when(personMapperMock.toSimpleOutputPersonDto(person)).thenReturn(simpleOutputPersonDto);

        SimpleOutputPersonDto dto = personServiceMock.getPersonByName("Juan");

        assertNotNull(dto);
        assertEquals("usuario1", dto.getUsername());
        assertEquals("Juan", dto.getName());
        assertEquals("Pérez", dto.getSurname());
        assertEquals("Madrid", dto.getCity());        verify(personRepositoryMock, times(1)).findFirstByName("Juan");
        verify(personMapperMock, times(1)).toSimpleOutputPersonDto(person);
    }

    @Test
    @DisplayName("Get Person by Name - Not Found")
    void getPersonByNameNotFoundTest() {
        when(personRepositoryMock.findFirstByName("Pedro")).thenReturn(null);

        assertThrows(EntityNotFoundException.class, () -> personServiceMock.getPersonByName("Pedro"));
        verify(personRepositoryMock, times(1)).findFirstByName("Pedro");
        verify(personMapperMock, never()).toSimpleOutputPersonDto(any());
    }

    @Test
    @DisplayName("Get All Persons - Success")
    void getAllPersonsTest() {
        List<Person> persons = List.of(person);

        when(personRepositoryMock.findAll()).thenReturn(persons);
        when(personMapperMock.toSimpleOutputPersonDto(person)).thenReturn(simpleOutputPersonDto);

        List<SimpleOutputPersonDto> result = personServiceMock.getAllPersons();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(personRepositoryMock, times(1)).findAll();
        verify(personMapperMock, times(persons.size())).toSimpleOutputPersonDto(any(Person.class));
    }

    @Test
    @DisplayName("Get All Persons - Empty List")
    void getAllPersonsEmptyTest() {
        when(personRepositoryMock.findAll()).thenReturn(List.of());

        assertThrows(EntityNotFoundException.class, () -> personServiceMock.getAllPersons());
        verify(personRepositoryMock, times(1)).findAll();
        verify(personMapperMock, never()).toSimpleOutputPersonDto(any());
    }
}
