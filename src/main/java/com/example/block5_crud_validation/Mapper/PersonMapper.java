package com.example.block5_crud_validation.Mapper;

import com.example.block5_crud_validation.Dto.Person.CreatePersonDto;
import com.example.block5_crud_validation.Dto.Person.GetPersonDto;
import com.example.block5_crud_validation.Dto.Person.UpdatePersonDto;
import com.example.block5_crud_validation.Entity.Person;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel="spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface PersonMapper {
    Person toEntity(CreatePersonDto createPersonDto);

    // This is necessary because, for some reason, the mapper does not map the 'id' attribute
    // unless explicitly specified.
    Person toEntity(UpdatePersonDto updatePersonDto);
    Person toEntity(GetPersonDto getPersonDto);

    // We can't use the same method name here because all three methods have the same signature.
    // Therefore, we must give them different names.

//    CreatePersonDto toDto(Person person);
//    UpdatePersonDto toDto(Person person);
//    GetPersonDto toDto(Person person);

    CreatePersonDto toCreateDto(Person person);
    UpdatePersonDto toUpdateDto(Person person);

    GetPersonDto toGetDto(Person person);
}
