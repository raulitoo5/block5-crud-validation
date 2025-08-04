package com.example.block5_crud_validation.Exception;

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
        return new ResponseEntity<>(new CustomError(404,ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<CustomError> handleUnprocessableEntity(UnprocessableEntityException ex){
        return new ResponseEntity<>(new CustomError(402, ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }
}
