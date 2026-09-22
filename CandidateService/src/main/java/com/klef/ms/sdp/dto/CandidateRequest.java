package com.klef.ms.sdp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Data
public class CandidateRequest 
{
	
	 private Long userId;
	
    @NotNull(message = "Election ID is required")
    private Long electionId;

    @NotBlank(message = "Candidate name is required")
    private String name;

    private String description;
}
