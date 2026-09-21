package com.klef.ms.sdp.dto;

import lombok.Data;

@Data
public class ResultResponse
{
    private Long resultId;
    private Long electionId;
    private Long candidateId;
    private Long voteCount;
    private String message;
}