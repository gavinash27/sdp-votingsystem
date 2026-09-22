package com.klef.ms.sdp.service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.UserClient;
import com.klef.ms.sdp.dto.ElectionRequest;
import com.klef.ms.sdp.dto.ElectionResponse;
import com.klef.ms.sdp.dto.UserResponse;
import com.klef.ms.sdp.entity.Election;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.repository.ElectionRepository;

@Service
public class ElectionServiceImpl
        implements ElectionService 
{
    @Autowired
    private ElectionRepository repository;
    
    @Autowired
    private UserClient userClient;


    @Override
    public ElectionResponse saveElection(
            ElectionRequest request) 
    {
        UserResponse user =
                userClient.getUserById(
                        request.getCreatedBy()
                );

        if (user == null) 
        {
            throw new ResourceNotFoundException(
                    "User not found with id : "
                    + request.getCreatedBy()
            );
        }

        if (!"ADMIN".equalsIgnoreCase(
                user.getRole())) 
        {
            throw new IllegalArgumentException(
                    "Only ADMIN users can create elections"
            );
        }

        if (!request.getEndDate()
                .isAfter(request.getStartDate())) 
        {
            throw new IllegalArgumentException(
                    "End date must be after start date"
            );
        }

        Election election =
                Election.builder()
                    .title(request.getTitle())
                    .startDate(request.getStartDate())
                    .endDate(request.getEndDate())
                    .createdBy(request.getCreatedBy())
                    .status(
                        calculateStatus(
                            request.getStartDate(),
                            request.getEndDate()
                        )
                    )
                    .build();

        Election savedElection =
                repository.save(election);

        return mapToResponse(savedElection);
    }


    @Override
    public List<ElectionResponse> getAllElections() 
    {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    @Override
    public ElectionResponse getElectionById(
            Long id) 
    {
        Election election =
                repository.findById(id)
                    .orElseThrow(() ->
                        new ResourceNotFoundException(
                            "Election not found with id : "
                            + id
                        )
                    );

        return mapToResponse(election);
    }


    @Override
    public ElectionResponse updateElection(
            Long id,
            ElectionRequest request) 
    {
        Election election =
                repository.findById(id)
                    .orElseThrow(() ->
                        new ResourceNotFoundException(
                            "Election not found with id : "
                            + id
                        )
                    );

        if (!request.getEndDate()
                .isAfter(request.getStartDate())) 
        {
            throw new IllegalArgumentException(
                    "End date must be after start date"
            );
        }

        election.setTitle(
                request.getTitle()
        );

        election.setStartDate(
                request.getStartDate()
        );

        election.setEndDate(
                request.getEndDate()
        );

        election.setStatus(
                calculateStatus(
                    request.getStartDate(),
                    request.getEndDate()
                )
        );

        Election updatedElection =
                repository.save(election);

        return mapToResponse(updatedElection);
    }


    @Override
    public void deleteElection(Long id) 
    {
        Election election =
                repository.findById(id)
                    .orElseThrow(() ->
                        new ResourceNotFoundException(
                            "Election not found with id : "
                            + id
                        )
                    );

        repository.delete(election);
    }


    private String calculateStatus(
            LocalDateTime startDate,
            LocalDateTime endDate) 
    {
        LocalDateTime now =
                LocalDateTime.now();

        if (now.isBefore(startDate)) 
        {
            return "UPCOMING";
        }

        if (now.isAfter(endDate)) 
        {
            return "CLOSED";
        }

        return "ACTIVE";
    }


    private ElectionResponse mapToResponse(
            Election election) 
    {
        return ElectionResponse.builder()
                .electionId(
                    election.getElectionId()
                )
                .title(
                    election.getTitle()
                )
                .startDate(
                    election.getStartDate()
                )
                .endDate(
                    election.getEndDate()
                )
                .status(
                    election.getStatus()
                )
                .createdBy(
                    election.getCreatedBy()
                )
                .build();
    }
}
