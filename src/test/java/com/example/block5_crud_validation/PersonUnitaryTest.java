package com.example.block5_crud_validation;

import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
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
}
