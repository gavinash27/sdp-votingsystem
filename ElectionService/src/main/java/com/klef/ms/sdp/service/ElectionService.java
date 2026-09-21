package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.ElectionRequest;
import com.klef.ms.sdp.dto.ElectionResponse;

public interface ElectionService 
{
    ElectionResponse saveElection(
            ElectionRequest request
    );

    List<ElectionResponse> getAllElections();

    ElectionResponse getElectionById(
            Long id
    );

    ElectionResponse updateElection(
            Long id,
            ElectionRequest request
    );

    void deleteElection(Long id);
}
