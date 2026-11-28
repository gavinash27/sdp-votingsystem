package com.klef.ms.sdp.dto;

import lombok.Data;

@Data
public class ElectionResponse {

    private Long id;
    private String name;
    private String status;
    private Boolean active;
}