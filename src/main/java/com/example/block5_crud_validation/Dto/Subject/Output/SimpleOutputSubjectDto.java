package com.example.block5_crud_validation.Dto.Subject.Output;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

// I have not used @Data because with this annotation, the toString method would be inherited,
// and we wouldn't be able to use the toString method from SubjectOutputDto.

@Getter
@Setter
public class SimpleOutputSubjectDto extends SubjectOutputDto{
}
