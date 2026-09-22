package com.klef.ms.sdp.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ElectionResponse 
{
    private Long electionId;

    private String title;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private String status;
    
    private Long createdBy;
}
