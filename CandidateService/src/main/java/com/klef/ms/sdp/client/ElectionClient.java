package com.klef.ms.sdp.client;

import com.klef.ms.sdp.dto.ElectionResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ELECTIONSERVICE")
public interface ElectionClient {

    @GetMapping("/election/display/{id}")
    ElectionResponse getElectionById(@PathVariable("id") Long id);
}