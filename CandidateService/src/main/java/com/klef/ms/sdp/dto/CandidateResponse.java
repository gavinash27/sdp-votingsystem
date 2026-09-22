package com.klef.ms.sdp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CandidateResponse 
{
	private Long userId;
	
    private Long candidateId;

    private Long electionId;

    private String name;

    private String description;
}
