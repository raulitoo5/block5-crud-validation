package com.example.block5_crud_validation.Domain.Exception.Exceptions;

public class AssignedConstraintViolationException extends RuntimeException{
    public AssignedConstraintViolationException(String message) {
        super(message);
    }
}
