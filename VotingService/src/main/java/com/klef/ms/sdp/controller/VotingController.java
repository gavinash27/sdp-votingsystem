package com.klef.ms.sdp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.VoteRequest;
import com.klef.ms.sdp.dto.VoteResponse;
import com.klef.ms.sdp.service.VoteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/voting")
public class VotingController
{
    @Autowired
    private VoteService voteService;
    
    @Value("${server.port}")
    private String port;


    @GetMapping("/")
    public String home()
    {
        return "CivicVote Voting Service";
    }

    @PostMapping
    public ResponseEntity<VoteResponse> castVote(@Valid @RequestBody VoteRequest voteRequest)
    {
        VoteResponse response = voteService.castVote(voteRequest);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{voteId}")
    public ResponseEntity<VoteResponse> getVoteById(@PathVariable Long voteId)
    {
        VoteResponse response = voteService.getVoteById(voteId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}