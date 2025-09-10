package com.example.block5_crud_validation.Exception;

import com.example.block5_crud_validation.Exception.Exceptions.DataBaseConnectionException;
import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.UnprocessableEntityException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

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
        return new ResponseEntity<>(new CustomError(422, ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(AssignedConstraintViolationException.class)
    public ResponseEntity<CustomError> handleRoleAssignedException(AssignedConstraintViolationException ex){
        return new ResponseEntity<>(new CustomError(409, ex.getMessage()), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DataBaseConnectionException.class)
    public ResponseEntity<CustomError> handleDataBaseConnectionException(DataBaseConnectionException ex){
        return new ResponseEntity<>(new CustomError(500, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<CustomError> handleNoResourceFoundException(NoResourceFoundException ex){
        return new ResponseEntity<>(new CustomError(404, ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    // If any custom exception is thrown, it will be processed by this ExceptionHandler
    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomError> handleException(Exception ex){
        return new ResponseEntity<>(new CustomError(500, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
