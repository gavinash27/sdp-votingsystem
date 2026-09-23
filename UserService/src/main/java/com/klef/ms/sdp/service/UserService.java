package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;

import com.klef.ms.sdp.dto.ElectionResponse;
import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.UserRequest;
import com.klef.ms.sdp.dto.UserResponse;

public interface UserService 
{
    UserResponse saveUser(UserRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);

    UserResponse userLogin(LoginRequest request);

    UserDetails loadUserByUsername(String username);
    
    List<ElectionResponse> getAvailableElections();
}