package com.klef.ms.sdp.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;

import com.klef.ms.sdp.dto.CandidateRequest;
import com.klef.ms.sdp.dto.CandidateResponse;
import com.klef.ms.sdp.service.CandidateService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/candidate")
public class CandidateController 
{
    @Autowired
    private CandidateService service;


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<CandidateResponse> saveCandidate(
            @Valid @RequestBody CandidateRequest request) {

        return new ResponseEntity<>(
                service.saveCandidate(request),
                HttpStatus.CREATED
        );
    }


    @GetMapping("/election/{electionId}")
    public ResponseEntity<List<CandidateResponse>>
    getCandidatesByElectionId(
            @PathVariable Long electionId)
    {
        return ResponseEntity.ok(
            service.getCandidatesByElectionId(
                electionId
            )
        );
    }


    @GetMapping("/display/{id}")
    public ResponseEntity<CandidateResponse>
    getCandidateById(
            @PathVariable Long id)
    {
        return ResponseEntity.ok(
            service.getCandidateById(id)
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCandidate(
            @PathVariable Long id) {

        service.deleteCandidate(id);

        return ResponseEntity.ok(
                "Candidate deleted successfully."
        );
    }
}
