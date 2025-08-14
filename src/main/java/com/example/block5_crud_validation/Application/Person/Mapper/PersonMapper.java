package com.example.block5_crud_validation.Application.Person.Mapper;

import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Input.CreatePersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Output.FullOutputPersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Output.SimpleOutputPersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Controller.Dto.Input.UpdatePersonDto;
import com.example.block5_crud_validation.Infraestructure.Person.Jpa.Person.PersonJpa;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel="spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface PersonMapper {
    PersonJpa toEntity(CreatePersonDto createPersonDto);

    // This is necessary because, for some reason, the mapper does not map the 'id' attribute
    // unless explicitly specified.
    PersonJpa toEntity(UpdatePersonDto updatePersonDto);
    PersonJpa toEntity(SimpleOutputPersonDto simpleOutputPersonDto);
    PersonJpa toEntity(FullOutputPersonDto fullOutputPersonDto);
    // We can't use the same method name here because all three methods have the same signature.
    // Therefore, we must give them different names.

//    CreatePersonDto toDto(Person person);
//    UpdatePersonDto toDto(Person person);
//    GetPersonDto toDto(Person person);

    CreatePersonDto toCreateDto(PersonJpa personJpa);
    UpdatePersonDto toUpdateDto(PersonJpa personJpa);
    SimpleOutputPersonDto toSimpleOutputPersonDto(PersonJpa personJpa);
    FullOutputPersonDto toFullOutputPersonDto(PersonJpa personJpa);
}
