package com.complaint.ai_analysis_service.dto;

import jakarta.validation.constraints.NotBlank;

public class AnalysisRequest {

    @NotBlank(message = "Complaint cannot be blank")
    private String complaint;

    public String getComplaint(){
        return complaint;
    }

    public void setComplaint(String complaint){
        this.complaint = complaint;
    }
}
