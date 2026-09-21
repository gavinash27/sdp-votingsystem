package com.klef.ms.sdp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResultRequest
{
    @NotNull
    private Long electionId;

    @NotNull
    private Long candidateId;

    @NotNull
    private Long voteCount;
}