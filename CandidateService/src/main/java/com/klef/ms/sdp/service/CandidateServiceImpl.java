package com.klef.ms.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.klef.ms.sdp.client.ElectionClient;
import com.klef.ms.sdp.client.UserClient;
import com.klef.ms.sdp.dto.CandidateRequest;
import com.klef.ms.sdp.dto.CandidateResponse;
import com.klef.ms.sdp.dto.ElectionResponse;
import com.klef.ms.sdp.dto.UserResponse;
import com.klef.ms.sdp.entity.Candidate;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.CandidateRepository;
import feign.FeignException;

@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository repository;
    private final UserClient userClient;
    private final ElectionClient electionClient;

    @Override
    public CandidateResponse saveCandidate(CandidateRequest request) {

    	UserResponse user;

    	try {
    	    user = userClient.getUserById(request.getUserId());
    	} catch (FeignException.NotFound e) {
    	    throw new ResourceNotFoundException(
    	            "User not found with ID: " + request.getUserId()
    	    );
    	}

    	if (!"CANDIDATE".equalsIgnoreCase(user.getRole())) {
    	    throw new IllegalArgumentException(
    	            "Only users with CANDIDATE role can register"
    	    );
    	}
    	
    	 ElectionResponse election;

         try {
             election = electionClient.getElectionById(request.getElectionId());
         } catch (FeignException.NotFound e) {
             throw new ResourceNotFoundException(
                     "Election not found with ID: " + request.getElectionId()
             );
         }

         if (election == null) {
             throw new ResourceNotFoundException(
                     "Election not found with ID: " + request.getElectionId()
             );
         }

        if (repository.existsByUserIdAndElectionId(
                request.getUserId(),
                request.getElectionId())) {

            throw new IllegalArgumentException(
                    "User is already registered as a candidate for this election"
            );
        }

        Candidate candidate = Candidate.builder()
                .userId(user.getId())
                .electionId(request.getElectionId())
                .name(user.getName())
                .description(request.getDescription())
                .build();

        Candidate savedCandidate = repository.save(candidate);

        return mapToResponse(savedCandidate);
    }

    @Override
    public List<CandidateResponse> getCandidatesByElectionId(
            Long electionId) {

        return repository
                .findByElectionId(electionId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CandidateResponse getCandidateById(Long id) {

        Candidate candidate = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate not found with id : " + id
                        )
                );

        return mapToResponse(candidate);
    }

    @Override
    public void deleteCandidate(Long id) {

        Candidate candidate = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate not found with id : " + id
                        )
                );

        repository.delete(candidate);
    }

    private CandidateResponse mapToResponse(Candidate candidate) {

        return CandidateResponse.builder()
                .userId(candidate.getUserId())
                .candidateId(candidate.getCandidateId())
                .electionId(candidate.getElectionId())
                .name(candidate.getName())
                .description(candidate.getDescription())
                .build();
    }
}
