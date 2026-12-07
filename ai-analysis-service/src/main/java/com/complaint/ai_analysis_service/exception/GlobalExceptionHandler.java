package com.complaint.ai_analysis_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidAIResponseException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidAIResponse(
            InvalidAIResponseException ex) {

        Map<String, Object> error = Map.of(
                "status", 502,
                "error", "Invalid AI Response",
                "message", ex.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body(error);
    }
}