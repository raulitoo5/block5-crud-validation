package com.example.block5_crud_validation.Exception;

import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.UnprocessableEntityException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.security.SignatureException;

// You can use @ControllerAdvice, but if you do, you must annotate each method with @ResponseBody
// (unless you're using @RestControllerAdvice, which includes it by default).
@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<CustomError> handleEntityNotFound(EntityNotFoundException ex){
        return new ResponseEntity<>(new CustomError(402,ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<CustomError> handleUnprocessableEntity(UnprocessableEntityException ex){
        return new ResponseEntity<>(new CustomError(422, ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(AssignedConstraintViolationException.class)
    public ResponseEntity<CustomError> handleRoleAssignedException(AssignedConstraintViolationException ex){
        return new ResponseEntity<>(new CustomError(409, ex.getMessage()), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<CustomError> handleSignatureException(SignatureException ex){
        return new ResponseEntity<>(new CustomError(401, ex.getMessage()), HttpStatus.UNAUTHORIZED);
    }
}
