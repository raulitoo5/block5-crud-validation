package com.example.block5_crud_validation.Exception;

import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.UnprocessableEntityException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// You can use @ControllerAdvice, but if you do, you must annotate each method with @ResponseBody
// (unless you're using @RestControllerAdvice, which includes it by default).
@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<CustomError> handleEntityNotFound(EntityNotFoundException ex){
        return new ResponseEntity<>(CustomError.builder().httpCode(404).message(ex.getMessage()).build(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<CustomError> handleUnprocessableEntity(UnprocessableEntityException ex){
        return new ResponseEntity<>(CustomError.builder().httpCode(422).message(ex.getMessage()).build(), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(AssignedConstraintViolationException.class)
    public ResponseEntity<CustomError> handleRoleAssignedException(AssignedConstraintViolationException ex){
        return new ResponseEntity<>(CustomError.builder().httpCode(409).message(ex.getMessage()).build(), HttpStatus.CONFLICT);
    }
}
