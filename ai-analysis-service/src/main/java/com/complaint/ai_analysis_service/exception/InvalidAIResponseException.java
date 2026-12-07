package com.complaint.ai_analysis_service.exception;

public class InvalidAIResponseException extends RuntimeException {

    public InvalidAIResponseException(String message) {
        super(message);
    }
}