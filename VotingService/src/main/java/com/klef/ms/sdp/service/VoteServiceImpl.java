package com.klef.ms.sdp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.UserClient;
import com.klef.ms.sdp.client.ElectionClient;
import com.klef.ms.sdp.client.CandidateClient;

import com.klef.ms.sdp.dto.UserResponse;
import com.klef.ms.sdp.dto.ElectionResponse;
import com.klef.ms.sdp.dto.CandidateResponse;
import com.klef.ms.sdp.dto.VoteRequest;
import com.klef.ms.sdp.dto.VoteResponse;

import com.klef.ms.sdp.entity.Vote;
import com.klef.ms.sdp.exception.AlreadyVotedException;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.VoteRepository;

import feign.FeignException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VoteServiceImpl implements VoteService {

    private final VoteRepository voteRepository;
    private final UserClient userClient;
    private final ElectionClient electionClient;
    private final CandidateClient candidateClient;

    @Override
    public VoteResponse castVote(VoteRequest voteRequest) {

        // 1. Validate User
        UserResponse user;

        try {
            user = userClient.getUserById(voteRequest.getUserId());
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException(
                    "User not found with ID: " + voteRequest.getUserId());
        }

        if (!"VOTER".equalsIgnoreCase(user.getRole())) {
            throw new IllegalArgumentException(
                    "Only users with VOTER role can vote");
        }

        // 2. Validate Election
        ElectionResponse election;

        try {
            election = electionClient.getElectionById(
                    voteRequest.getElectionId());
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException(
                    "Election not found with ID: "
                    + voteRequest.getElectionId());
        }

        boolean isActive = Boolean.TRUE.equals(election.getActive())
                || "ACTIVE".equalsIgnoreCase(election.getStatus());

        if (!isActive) {
            throw new IllegalArgumentException(
                    "Voting is not allowed. Election is not active");
        }

        // 3. Validate Candidate
        CandidateResponse candidate;

        try {
            candidate = candidateClient.getCandidateById(
                    voteRequest.getCandidateId());
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException(
                    "Candidate not found with ID: "
                    + voteRequest.getCandidateId());
        }

        // Verify candidate belongs to the selected election
        if (!candidate.getElectionId().equals(
                voteRequest.getElectionId())) {

            throw new IllegalArgumentException(
                    "Candidate does not belong to this election");
        }

        // 4. Check Duplicate Voting
        boolean alreadyVoted =
                voteRepository.existsByUserIdAndElectionId(
                        voteRequest.getUserId(),
                        voteRequest.getElectionId());

        if (alreadyVoted) {
            throw new AlreadyVotedException(
                    "User has already voted in this election");
        }

        // 5. Save Vote
        Vote vote = new Vote();

        BeanUtils.copyProperties(voteRequest, vote);

        vote.setVotedAt(LocalDateTime.now());

        Vote savedVote = voteRepository.save(vote);

        VoteResponse response = new VoteResponse();

        BeanUtils.copyProperties(savedVote, response);

        response.setMessage("Vote cast successfully");

        return response;
    }

    @Override
    public VoteResponse getVoteById(Long voteId) {

        Vote vote = voteRepository.findById(voteId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Vote not found with id: " + voteId));

        VoteResponse response = new VoteResponse();

        BeanUtils.copyProperties(vote, response);

        return response;
    }

    @Override
    public List<VoteResponse> getAllVotes() {

        List<Vote> votes = voteRepository.findAll();

        return votes.stream().map(vote -> {
            VoteResponse response = new VoteResponse();
            BeanUtils.copyProperties(vote, response);
            return response;
        }).toList();
    }
}