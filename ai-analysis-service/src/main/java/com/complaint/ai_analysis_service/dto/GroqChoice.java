package com.complaint.ai_analysis_service.dto;

public class GroqChoice {

    private GroqResponseMessage message;

    public GroqResponseMessage getMessage() {
        return message;
    }

    public void setMessage(GroqResponseMessage message) {
        this.message = message;
    }
}