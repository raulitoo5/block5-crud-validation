package com.example.block5_crud_validation.Domain.Exception.Exceptions;

public class UnprocessableEntityException extends RuntimeException{
    public UnprocessableEntityException(String message){
        super(message);
    }
}
