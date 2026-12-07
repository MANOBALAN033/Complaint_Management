package com.complaint.ai_analysis_service.controller;

import com.complaint.ai_analysis_service.dto.AnalysisRequest;
import com.complaint.ai_analysis_service.dto.AnalysisResponse;
import com.complaint.ai_analysis_service.dto.GroqResponse;
import com.complaint.ai_analysis_service.service.AnalysisService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnalysisController {

    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @GetMapping("/api/analysis/health")
    public ResponseEntity<String> getHealth() {
        return ResponseEntity.status(HttpStatus.OK).body("AI Analysis Service is running");
    }

    @PostMapping("/api/analysis")
    public ResponseEntity<AnalysisResponse> postHealth(
            @Valid @RequestBody AnalysisRequest analysisRequest) {

        AnalysisResponse result = analysisService.analyze(
                analysisRequest.getComplaint()
        );

        return ResponseEntity.ok(result);
    }
}
