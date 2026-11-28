package com.klef.ms.sdp.client;

import java.util.List;

import com.klef.ms.sdp.dto.VoteResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "VOTINGSERVICE")
public interface VotingClient {

    @GetMapping("/voting/all")
    List<VoteResponse> getAllVotes();
}