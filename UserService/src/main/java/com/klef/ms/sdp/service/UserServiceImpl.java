package com.klef.ms.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.UserRequest;
import com.klef.ms.sdp.dto.UserResponse;
import com.klef.ms.sdp.entity.Role;
import com.klef.ms.sdp.entity.User;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.exception.UnauthorizedException;
import com.klef.ms.sdp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;


    // =========================
    // CREATE USER
    // =========================

    @Override
    public UserResponse saveUser(UserRequest request) {

        Role userRole;

        try {

            userRole = Role.valueOf(
                    request.getRole()
                            .trim()
                            .toUpperCase()
            );

        } catch (Exception e) {

            throw new IllegalArgumentException(
                    "Role must be ADMIN or VOTER"
            );
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .contact(request.getContact())
                .role(userRole)
                .build();

        User savedUser = repository.save(user);

        return mapToResponse(savedUser);
    }


    // =========================
    // READ ALL USERS
    // =========================

    @Override
    public List<UserResponse> getAllUsers() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    // =========================
    // READ USER BY ID
    // =========================

    @Override
    public UserResponse getUserById(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : " + id
                        )
                );

        return mapToResponse(user);
    }


    // =========================
    // UPDATE USER
    // =========================

    @Override
    public UserResponse updateUser(
            Long id,
            UserRequest request) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : " + id
                        )
                );

        Role userRole;

        try {

            userRole = Role.valueOf(
                    request.getRole()
                            .trim()
                            .toUpperCase()
            );

        } catch (Exception e) {

            throw new IllegalArgumentException(
                    "Role must be ADMIN or VOTER"
            );
        }

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setContact(request.getContact());
        user.setRole(userRole);

        User updatedUser = repository.save(user);

        return mapToResponse(updatedUser);
    }


    // =========================
    // DELETE USER
    // =========================

    @Override
    public void deleteUser(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : " + id
                        )
                );

        repository.delete(user);
    }


    // =========================
    // LOGIN
    // =========================
    
    @Override
    public UserResponse userLogin(LoginRequest request) {

        User user = repository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UnauthorizedException(
                                "Invalid Email or Password"
                        )
                );

        if (!user.getPassword().equals(request.getPassword())) {

            throw new UnauthorizedException(
                    "Invalid Email or Password"
            );
        }

        return mapToResponse(user);
    }


    // =========================
    // MAP ENTITY TO RESPONSE
    // =========================

    private UserResponse mapToResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .contact(user.getContact())
                .role(user.getRole().name())
                .build();
    }
}