package com.securelife.claim.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleException(Exception ex) {
        return Map.of(
                "status", "FAILED",
                "message", ex.getMessage(),
                "timestamp", LocalDateTime.now().toString()
        );
    }
}
