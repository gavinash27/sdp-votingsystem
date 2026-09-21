package com.klef.ms.sdp.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.CandidateRequest;
import com.klef.ms.sdp.dto.CandidateResponse;
import com.klef.ms.sdp.entity.Candidate;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.CandidateRepository;
import com.klef.ms.sdp.repository.ElectionRepository;

@Service
public class CandidateServiceImpl
        implements CandidateService 
{
    @Autowired
    private CandidateRepository repository;

    @Autowired
    private ElectionRepository electionRepository;


    @Override
    public CandidateResponse saveCandidate(
            CandidateRequest request) 
    {
        electionRepository
            .findById(request.getElectionId())
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Election not found with id : "
                    + request.getElectionId()
                )
            );

        Candidate candidate =
                Candidate.builder()
                    .electionId(
                        request.getElectionId()
                    )
                    .name(
                        request.getName()
                    )
                    .description(
                        request.getDescription()
                    )
                    .build();

        Candidate savedCandidate =
                repository.save(candidate);

        return mapToResponse(savedCandidate);
    }


    @Override
    public List<CandidateResponse>
    getCandidatesByElectionId(
            Long electionId) 
    {
        return repository
                .findByElectionId(electionId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    @Override
    public CandidateResponse
    getCandidateById(Long id) 
    {
        Candidate candidate =
                repository.findById(id)
                    .orElseThrow(() ->
                        new ResourceNotFoundException(
                            "Candidate not found with id : "
                            + id
                        )
                    );

        return mapToResponse(candidate);
    }


    @Override
    public void deleteCandidate(Long id) 
    {
        Candidate candidate =
                repository.findById(id)
                    .orElseThrow(() ->
                        new ResourceNotFoundException(
                            "Candidate not found with id : "
                            + id
                        )
                    );

        repository.delete(candidate);
    }


    private CandidateResponse mapToResponse(
            Candidate candidate) 
    {
        return CandidateResponse.builder()
                .candidateId(
                    candidate.getCandidateId()
                )
                .electionId(
                    candidate.getElectionId()
                )
                .name(
                    candidate.getName()
                )
                .description(
                    candidate.getDescription()
                )
                .build();
    }
}
