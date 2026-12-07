package com.complaint.ai_analysis_service.service;

import com.complaint.ai_analysis_service.client.GroqClient;
import com.complaint.ai_analysis_service.dto.AnalysisResponse;
import com.complaint.ai_analysis_service.dto.GroqResponse;
import com.complaint.ai_analysis_service.exception.InvalidAIResponseException;
import com.complaint.ai_analysis_service.util.PromptBuilder;
import jakarta.validation.Validator;
import jakarta.validation.ConstraintViolation;
import java.util.Set;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Service;

@Service
public class AnalysisService {

    private final PromptBuilder promptBuilder;
    private final GroqClient groqClient;
    private final ObjectMapper objectMapper;
    private final Validator validator;

    public AnalysisService(
            PromptBuilder promptBuilder,
            GroqClient groqClient,
            ObjectMapper objectMapper,
            Validator validator) {

        this.promptBuilder = promptBuilder;
        this.groqClient = groqClient;
        this.objectMapper = objectMapper;
        this.validator = validator;
    }

    public AnalysisResponse analyze(String complaint) {

        String prompt = promptBuilder.buildPrompt(complaint);

        GroqResponse groqResponse = groqClient.analyze(prompt);

        if (groqResponse == null ||
                groqResponse.getChoices() == null ||
                groqResponse.getChoices().isEmpty() ||
                groqResponse.getChoices().get(0).getMessage() == null) {
            throw new IllegalStateException("Invalid response received from Groq");
        }

        String content = groqResponse.getChoices()
                .get(0)
                .getMessage()
                .getContent();

        try {
            AnalysisResponse response =
                    objectMapper.readValue(content, AnalysisResponse.class);

            Set<ConstraintViolation<AnalysisResponse>> violations =
                    validator.validate(response);

            if (!violations.isEmpty()) {
                throw new InvalidAIResponseException(
                        "AI generated an invalid response: " + violations
                );
            }

            return response;

        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Failed to parse AI-generated JSON", e
            );
        }
    }
}