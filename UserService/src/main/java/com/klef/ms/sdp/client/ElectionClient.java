package com.klef.ms.sdp.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.klef.ms.sdp.dto.ElectionResponse;

@FeignClient(name = "ElectionService")
public interface ElectionClient {

    @GetMapping("/election/displayall")
    List<ElectionResponse> getAllElections();
}