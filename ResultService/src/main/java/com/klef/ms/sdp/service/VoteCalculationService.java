package com.klef.ms.sdp.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.VotingClient;
import com.klef.ms.sdp.dto.VoteResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VoteCalculationService {

    private final VotingClient votingClient;

    public Map<Long, Long> calculateResults(Long electionId) {

        List<VoteResponse> votes = votingClient.getAllVotes();

        return votes.stream()
                .filter(vote -> vote.getElectionId().equals(electionId))
                .collect(Collectors.groupingBy(
                        VoteResponse::getCandidateId,
                        Collectors.counting()
                ));
    }
}