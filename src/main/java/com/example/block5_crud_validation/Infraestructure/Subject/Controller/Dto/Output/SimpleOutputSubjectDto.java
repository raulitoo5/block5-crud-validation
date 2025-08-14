package com.example.block5_crud_validation.Infraestructure.Subject.Controller.Dto.Output;

import lombok.Getter;
import lombok.Setter;

// I have not used @Data because with this annotation, the toString method would be inherited,
// and we wouldn't be able to use the toString method from SubjectOutputDto.

@Getter
@Setter
public class SimpleOutputSubjectDto extends SubjectOutputDto{
}
