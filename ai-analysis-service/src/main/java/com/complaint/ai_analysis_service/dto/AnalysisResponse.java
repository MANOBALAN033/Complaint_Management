package com.complaint.ai_analysis_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class AnalysisResponse {

    @NotBlank(message ="This field should not be blank")
    private String category;
    @NotBlank(message ="Priority cannot be blank")
    @Pattern(
            regexp = "High|Medium|Low",
            message = "Priority must be High, Medium, or Low"
    )
    private String priority;
    @NotBlank(message = "Suggested reply cannot be blank")
    private String suggestedReply;

    public AnalysisResponse(String category,String priority,String suggestedReply){
        this.category=category;
        this.priority=priority;
        this.suggestedReply=suggestedReply;
    }

    public AnalysisResponse() {
    }

    public String getCategory(){
        return category;
    }

    public String getPriority(){
        return priority;
    }

    public String getSuggestedReply(){
        return suggestedReply;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public void setPriority(String priority){
        this.priority = priority;
    }

    public void setSuggestedReply(String suggestedReply){
        this.suggestedReply = suggestedReply;
    }
}
