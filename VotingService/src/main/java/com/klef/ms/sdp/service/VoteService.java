package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.VoteRequest;
import com.klef.ms.sdp.dto.VoteResponse;


public interface VoteService
{
    VoteResponse castVote(VoteRequest voteRequest);

    VoteResponse getVoteById(Long voteId);
    
    List<VoteResponse> getAllVotes();
}