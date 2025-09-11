package com.example.block5_crud_validation.Exception;

import com.example.block5_crud_validation.Exception.Exceptions.EntityNotFoundException;
import com.example.block5_crud_validation.Exception.Exceptions.AssignedConstraintViolationException;
import com.example.block5_crud_validation.Exception.Exceptions.UnprocessableEntityException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getDefaultMessage()) // <- este es tu mensaje de @NotBlank
                .toList();


        // Puedes unirlos en un solo string si quieres
        String errorMessage = String.join(", ", errors);
        return new ResponseEntity<>(new CustomError(409, errorMessage), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomError> handleException(Exception ex){
        return new ResponseEntity<>(new CustomError(409, ex.getMessage()), HttpStatus.CONFLICT);
    }
}
