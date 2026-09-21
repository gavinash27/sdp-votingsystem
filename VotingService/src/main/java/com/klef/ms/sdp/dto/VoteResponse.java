package com.klef.ms.sdp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class VoteResponse
{
    private Long voteId;
    private Long userId;
    private Long electionId;
    private Long candidateId;
    private LocalDateTime votedAt;
    private String message;
}