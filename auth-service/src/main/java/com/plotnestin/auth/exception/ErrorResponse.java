package com.plotnestin.auth.exception;

import java.time.Instant;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Getter;

// Frontend yehi shape padhta hai: status, message, fieldErrors
@Getter
@AllArgsConstructor
public class ErrorResponse {

    private int status;
    private String message;
    private Map<String, String> fieldErrors;
    private Instant timestamp;
}
