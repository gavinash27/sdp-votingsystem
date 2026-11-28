package com.klef.ms.sdp.client;

import com.klef.ms.sdp.dto.CandidateResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CANDIDATESERVICE")
public interface CandidateClient {

    @GetMapping("/candidate/display/{id}")
    CandidateResponse getCandidateById(@PathVariable("id") Long id);
}