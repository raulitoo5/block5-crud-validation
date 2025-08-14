package com.example.block5_crud_validation.Domain.Exception;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class CustomError {
    @JsonProperty("timestamp")
    private LocalDate timestamp;

    @JsonProperty("httpCode")
    private int httpCode;

    @JsonProperty("message")
    private String message;

    public CustomError(int httpCode, String message){
        this.timestamp = LocalDate.now();
        this.httpCode = httpCode;
        this.message = message;
    }
}
