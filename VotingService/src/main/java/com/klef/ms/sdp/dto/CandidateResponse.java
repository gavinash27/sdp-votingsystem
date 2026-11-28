package com.klef.ms.sdp.dto;

import lombok.Data;

@Data
public class CandidateResponse {

    private Long candidateId;
    private Long userId;
    private Long electionId;
    private String name;
    private String description;
}