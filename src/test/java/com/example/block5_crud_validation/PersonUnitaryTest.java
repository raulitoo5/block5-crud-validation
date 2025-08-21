package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Dto.Person.Output.PersonOutputDto;
import com.example.block5_crud_validation.Dto.Person.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Entity.Person;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Service.PersonService.PersonServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.util.Assert;

import java.sql.Date;
import java.time.LocalDate;
import java.util.*;

import static org.hamcrest.Matchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PersonUnitaryTest {

    @Mock
    private PersonRepository personRepositoryMock;


    @InjectMocks
    private PersonServiceImpl personServiceMock;

    @Mock
    private PersonMapper personMapperMock;

    @Test
    public void savePerson(){
        CreatePersonDto dto = new CreatePersonDto();
        dto.setUsername("usuario1");
        dto.setPassword("123456");
        dto.setName("Juan");
        dto.setSurname("Pérez");
        dto.setCompanyEmail("juan@empresa.com");
        dto.setCity("Madrid");
        dto.setActive(true);
        dto.setCreatedDate(Date.valueOf("2025-08-19"));

        Person savedPerson = new Person();
        savedPerson.setId(1);
        savedPerson.setUsername(dto.getUsername());
        savedPerson.setPassword(dto.getPassword());
        savedPerson.setName(dto.getName());
        savedPerson.setSurname(dto.getSurname());
        savedPerson.setCompanyEmail(dto.getCompanyEmail());
        savedPerson.setCity(dto.getCity());
        savedPerson.setActive(dto.isActive());
        savedPerson.setCreatedDate(dto.getCreatedDate().toLocalDate());


        when(personMapperMock.toEntity(dto)).thenReturn(savedPerson);
        // Mock: simulates that the repository saves and returns this person
        // This line makes it so that when the personService save method is executed,
        // the line personRepository.save returns savedPerson, which is what we indicated in the when clause.
        when(personRepositoryMock.save(Mockito.<Person>any())).thenReturn(savedPerson);

        Boolean result = personServiceMock.save(dto);

        Assertions.assertNotNull(result);
        Assertions.assertTrue(result);
        verify(personRepositoryMock, times(1)).save(Mockito.<Person>any());
    }

    /**
     * This test checks that the modifyPerson method works correctly.
     *
     * Steps performed in this test:
     * 1. An UpdatePersonDto object (dto) is created to simulate the input data for the update.
     * 2. A Person object (personRecovery) is created to simulate the existing person retrieved from the repository via findById.
     * 3. A Person object (savedPerson) is created to represent the expected result after applying the updates from the DTO.
     */
    @Test
    public void modifyPersonTest() {
        UpdatePersonDto dto = new UpdatePersonDto();
        dto.setId(1);
        dto.setUsername("usuario1");
        dto.setPassword("123456");
        dto.setName("Juan");
        dto.setSurname("Pérez");
        dto.setCity("Madrid");

        Person personRecovery = Person.builder()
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
                .student(null)  // si no quieres asociar student por ahora
                .teacher(null)  // si no quieres asociar teacher por ahora
                .build();


        Optional<Person> personAux = Optional.of(personRecovery);

        Person savedPerson = Person.builder()
                .id(1)
                .username(dto.getUsername())
                .password(dto.getPassword())
                .name(dto.getName())
                .surname(dto.getSurname())
                .city(dto.getCity())
                .companyEmail(personRecovery.getCompanyEmail()) // mantener campos no modificados
                .active(personRecovery.isActive())
                .createdDate(personRecovery.getCreatedDate())
                .imageUrl(personRecovery.getImageUrl())
                .terminationDate(personRecovery.getTerminationDate())
                .student(null)
                .teacher(null)
                .build();


        when(personMapperMock.toEntity(dto)).thenReturn(savedPerson);
        when(personRepositoryMock.findById(1)).thenReturn(personAux);
        when(personRepositoryMock.save(savedPerson)).thenReturn(savedPerson);

        Person person = personServiceMock.modifyPerson(dto);

        Assertions.assertEquals("usuario1", person.getUsername());
        Assertions.assertEquals(dto.getUsername(), person.getUsername());
        Assertions.assertEquals(dto.getPassword(), person.getPassword());
        Assertions.assertEquals(dto.getName(), person.getName());
        Assertions.assertEquals(dto.getSurname(), person.getSurname());
        Assertions.assertEquals(dto.getCity(), person.getCity());
        Assertions.assertEquals(personRecovery.getCompanyEmail(), person.getCompanyEmail()); // campos no modificados
        Assertions.assertTrue(person.isActive()); // si no debería cambiar

        verify(personMapperMock, times(1)).toEntity(dto);
        verify(personRepositoryMock, times(1)).findById(1);
        verify(personRepositoryMock, times(1)).save(savedPerson);
    }

    @Test
    public void deletePersonTest(){
        Person personRecovery = Person.builder()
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
                .student(null)  // si no quieres asociar student por ahora
                .teacher(null)  // si no quieres asociar teacher por ahora
                .build();


        Optional<Person> personAux = Optional.of(personRecovery);

        when(personRepositoryMock.findById(1)).thenReturn(personAux);
        doNothing().when(personRepositoryMock).deleteById(1);

        Boolean deleted = personServiceMock.deletePerson(1);

        Assertions.assertTrue(deleted);

        verify(personRepositoryMock,times(1)).findById(1);
        verify(personRepositoryMock,times(1)).deleteById(1);
    }

    @Test
    public void getPersonByIdTest(){
        Person personRecovery = Person.builder()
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
                .student(null)  // si no quieres asociar student por ahora
                .teacher(null)  // si no quieres asociar teacher por ahora
                .build();

        Optional<Person> personAux = Optional.of(personRecovery);

        SimpleOutputPersonDto simplePersonOutputDto = new SimpleOutputPersonDto();
        simplePersonOutputDto.setUsername(personRecovery.getUsername());
        simplePersonOutputDto.setName(personRecovery.getName());
        simplePersonOutputDto.setSurname(personRecovery.getSurname());
        simplePersonOutputDto.setCompanyEmail(personRecovery.getCompanyEmail());
        simplePersonOutputDto.setCity(personRecovery.getCity());
        simplePersonOutputDto.setImageUrl(personRecovery.getImageUrl());

        when(personRepositoryMock.findById(1)).thenReturn(personAux);
        when(personMapperMock.toSimpleOutputPersonDto(personAux.get())).thenReturn(simplePersonOutputDto);

        Optional<SimpleOutputPersonDto> personDto = personServiceMock.getPersonById(1);

        Assertions.assertTrue(personDto.isPresent());
        Assertions.assertEquals("carlosM", personDto.get().getUsername());
        Assertions.assertEquals("Carlos", personDto.get().getName());
        Assertions.assertEquals("Martínez", personDto.get().getSurname());
        Assertions.assertEquals("carlos.martinez@empresa.com", personDto.get().getCompanyEmail());
        Assertions.assertEquals("Valencia", personDto.get().getCity());
        Assertions.assertEquals("https://example.com/carlos.jpg", personDto.get().getImageUrl());

        verify(personRepositoryMock, times(1)).findById(1);
        verify(personMapperMock, times(1)).toSimpleOutputPersonDto(personAux.get());
    }

    @Test
    public void getPersonByNameTest(){
        Person personRecovery = Person.builder()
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
                .student(null)  // si no quieres asociar student por ahora
                .teacher(null)  // si no quieres asociar teacher por ahora
                .build();

        Optional<Person> personAux = Optional.of(personRecovery);

        SimpleOutputPersonDto simplePersonOutputDto = new SimpleOutputPersonDto();
        simplePersonOutputDto.setUsername(personRecovery.getUsername());
        simplePersonOutputDto.setName(personRecovery.getName());
        simplePersonOutputDto.setSurname(personRecovery.getSurname());
        simplePersonOutputDto.setCompanyEmail(personRecovery.getCompanyEmail());
        simplePersonOutputDto.setCity(personRecovery.getCity());
        simplePersonOutputDto.setImageUrl(personRecovery.getImageUrl());

        when(personRepositoryMock.findFirstByName("Raul")).thenReturn(personAux.get());
        when(personMapperMock.toSimpleOutputPersonDto(personAux.get())).thenReturn(simplePersonOutputDto);

        SimpleOutputPersonDto dtoService = personServiceMock.getPersonByName("Raul");

        Assertions.assertNotNull(dtoService);

        Assertions.assertEquals("carlosM", dtoService.getUsername());
        Assertions.assertEquals("Carlos", dtoService.getName());
        Assertions.assertEquals("Martínez", dtoService.getSurname());
        Assertions.assertEquals("carlos.martinez@empresa.com", dtoService.getCompanyEmail());
        Assertions.assertEquals("Valencia", dtoService.getCity());
        Assertions.assertEquals("https://example.com/carlos.jpg", dtoService.getImageUrl());

        verify(personMapperMock, times(1)).toSimpleOutputPersonDto(personAux.get());
        verify(personRepositoryMock, times(1)).findFirstByName("Raul");
    }

    @Test
    public void getAllPersonsTest(){
        List<Person> persons = Arrays.asList(
                Person.builder().id(1).username("carlosM").name("Carlos").surname("Martínez")
                        .companyEmail("carlos.martinez@empresa.com").city("Valencia").active(true)
                        .createdDate(LocalDate.of(2025, 8, 21)).imageUrl("https://example.com/carlos.jpg")
                        .student(null).teacher(null).build(),
                Person.builder().id(2).username("anaR").name("Ana").surname("Rodríguez")
                        .companyEmail("ana.rodriguez@empresa.com").city("Madrid").active(true)
                        .createdDate(LocalDate.of(2025, 7, 15)).imageUrl("https://example.com/ana.jpg")
                        .student(null).teacher(null).build()
        );

        SimpleOutputPersonDto dto1 = new SimpleOutputPersonDto();
        dto1.setUsername("carlosM");
        dto1.setName("Carlos");
        dto1.setSurname("Martínez");
        dto1.setCompanyEmail("carlos.martinez@empresa.com");
        dto1.setCity("Valencia");
        dto1.setImageUrl("https://example.com/carlos.jpg");

        SimpleOutputPersonDto dto2 = new SimpleOutputPersonDto();
        dto2.setUsername("anaR");
        dto2.setName("Ana");
        dto2.setSurname("Rodríguez");
        dto2.setCompanyEmail("ana.rodriguez@empresa.com");
        dto2.setCity("Madrid");
        dto2.setImageUrl("https://example.com/ana.jpg");

        List<SimpleOutputPersonDto> dtos = Arrays.asList(dto1, dto2);


        when(personRepositoryMock.findAll()).thenReturn(persons);

        for(int i = 0; i<dtos.size(); i++){
            when(personMapperMock.toSimpleOutputPersonDto(persons.get(i))).thenReturn(dtos.get(i));
        }

        List<SimpleOutputPersonDto> personsAux = personServiceMock.getAllPersons();

        Assertions.assertNotNull(personsAux);
        Assertions.assertEquals(persons.size(), personsAux.size());
        for (int i = 0; i < persons.size(); i++) {
            Person person = persons.get(i);
            SimpleOutputPersonDto expectedDto = dtos.get(i);

            Assertions.assertEquals(expectedDto.getUsername(), person.getUsername());
            Assertions.assertEquals(expectedDto.getName(), person.getName());
            Assertions.assertEquals(expectedDto.getSurname(), person.getSurname());
            Assertions.assertEquals(expectedDto.getCompanyEmail(), person.getCompanyEmail());
            Assertions.assertEquals(expectedDto.getCity(), person.getCity());
            Assertions.assertEquals(expectedDto.getImageUrl(), person.getImageUrl());
        }

        verify(personRepositoryMock, times(1)).findAll();
        verify(personMapperMock, times(persons.size())).toSimpleOutputPersonDto(Mockito.any());
    }
}
