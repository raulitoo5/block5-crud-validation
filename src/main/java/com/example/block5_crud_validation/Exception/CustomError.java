package com.example.block5_crud_validation.Exception;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
public class CustomError {
    @JsonProperty("timeStamp")
    private LocalDate timeStamp;

    @JsonProperty("status_code")
    private int httpCode;

    @JsonProperty("message")
    private String message;

    public CustomError(int httpCode, String message){
        this.timeStamp = LocalDate.now();
        this.httpCode = httpCode;
        this.message = message;
    }
}
