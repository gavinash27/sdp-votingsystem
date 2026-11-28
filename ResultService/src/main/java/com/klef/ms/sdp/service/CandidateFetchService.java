package com.klef.ms.sdp.service;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.CandidateClient;
import com.klef.ms.sdp.dto.CandidateResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CandidateFetchService {

    private final CandidateClient candidateClient;

    public CandidateResponse getCandidateById(Long candidateId) {
        return candidateClient.getCandidateById(candidateId);
    }
}