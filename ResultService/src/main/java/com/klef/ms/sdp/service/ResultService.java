package com.klef.ms.sdp.service;

import com.klef.ms.sdp.dto.ResultRequest;
import com.klef.ms.sdp.dto.ResultResponse;

public interface ResultService
{
    ResultResponse addResult(ResultRequest resultRequest);

    ResultResponse getResultById(Long resultId);
}