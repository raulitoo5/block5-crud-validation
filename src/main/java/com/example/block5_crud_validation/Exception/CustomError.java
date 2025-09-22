package com.example.block5_crud_validation.Exception;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomError {
    @JsonProperty("timestamp")
    // If no date is provided, the object will be initialized with the current date
    @Builder.Default
    private LocalDate timestamp = LocalDate.now();

    @JsonProperty("httpCode")
    private int httpCode;

    @JsonProperty("message")
    private String message;
}
