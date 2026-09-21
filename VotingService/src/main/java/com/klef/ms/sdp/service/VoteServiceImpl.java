package com.klef.ms.sdp.service;

import java.time.LocalDateTime;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.VoteRequest;
import com.klef.ms.sdp.dto.VoteResponse;
import com.klef.ms.sdp.entity.Vote;
import com.klef.ms.sdp.exception.AlreadyVotedException;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.VoteRepository;

@Service
public class VoteServiceImpl implements VoteService
{
    @Autowired
    private VoteRepository voteRepository;

    @Override
    public VoteResponse castVote(VoteRequest voteRequest)
    {
        boolean alreadyVoted = voteRepository.existsByUserIdAndElectionId(
                voteRequest.getUserId(),
                voteRequest.getElectionId());

        if(alreadyVoted)
        {
            throw new AlreadyVotedException("User has already voted in this election");
        }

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
    public VoteResponse getVoteById(Long voteId)
    {
        Vote vote = voteRepository.findById(voteId)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Vote not found with id: " + voteId));

        VoteResponse response = new VoteResponse();

        BeanUtils.copyProperties(vote, response);

        return response;
    }
}