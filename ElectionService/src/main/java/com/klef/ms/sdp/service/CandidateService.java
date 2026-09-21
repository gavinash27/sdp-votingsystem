package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.CandidateRequest;
import com.klef.ms.sdp.dto.CandidateResponse;

public interface CandidateService 
{
    CandidateResponse saveCandidate(
            CandidateRequest request
    );

    List<CandidateResponse> getCandidatesByElectionId(
            Long electionId
    );

    CandidateResponse getCandidateById(
            Long id
    );

    void deleteCandidate(Long id);
}
