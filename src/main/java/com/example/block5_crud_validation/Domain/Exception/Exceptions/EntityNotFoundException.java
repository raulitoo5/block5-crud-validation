package com.example.block5_crud_validation.Domain.Exception.Exceptions;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message){
        super(message);
    }
}
