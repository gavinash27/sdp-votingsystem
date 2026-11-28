package com.klef.ms.sdp.dto;

import lombok.Data;

@Data
public class ElectionResponse {

    private Long electionId;
    private String title;
    private String description;
    private String status;
}