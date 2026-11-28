package com.klef.ms.sdp.service;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.ElectionClient;
import com.klef.ms.sdp.dto.ElectionResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ElectionFetchService {

    private final ElectionClient electionClient;

    public ElectionResponse getElectionById(Long electionId) {
        return electionClient.getElectionById(electionId);
    }
}