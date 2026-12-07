package com.complaint.ai_analysis_service.client;

import com.complaint.ai_analysis_service.dto.GroqMessage;
import com.complaint.ai_analysis_service.dto.GroqRequest;

import com.complaint.ai_analysis_service.dto.GroqResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class GroqClient {

    private final RestClient restClient;

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    public GroqClient() {
        this.restClient = RestClient.create();
    }

    public GroqResponse analyze(String prompt) {

        GroqRequest request = new GroqRequest(
                "openai/gpt-oss-20b",
                List.of(
                        new GroqMessage("user", prompt)
                )
        );

        return restClient.post()
                .uri(apiUrl)
                .header("Authorization", "Bearer " + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(GroqResponse.class);
    }
}