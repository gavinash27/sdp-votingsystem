package com.klef.ms.sdp.client;

import com.klef.ms.sdp.dto.UserResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USERSERVICE")
public interface UserClient {

    @GetMapping("/user/display/{id}")
    UserResponse getUserById(@PathVariable("id") Long id);
}