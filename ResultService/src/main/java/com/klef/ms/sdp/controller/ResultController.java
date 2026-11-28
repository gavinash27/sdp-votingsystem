package com.klef.ms.sdp.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.ResultResponse;
import com.klef.ms.sdp.dto.ElectionResponse;
import com.klef.ms.sdp.dto.CandidateResponse;

import com.klef.ms.sdp.service.ResultService;
import com.klef.ms.sdp.service.VoteCalculationService;
import com.klef.ms.sdp.service.ElectionFetchService;
import com.klef.ms.sdp.service.CandidateFetchService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/results")
@Tag(name = "Result API", description = "APIs for calculating and retrieving election results")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;
    private final VoteCalculationService voteCalculationService;
    private final ElectionFetchService electionFetchService;
    private final CandidateFetchService candidateFetchService;

    @Operation(
        summary = "Calculate election results automatically",
        description = "Fetches votes from VotingService and calculates candidate-wise vote counts"
    )
    @PostMapping("/calculate/{electionId}")
    public ResponseEntity<Map<Long, Long>> calculateResults(
            @PathVariable Long electionId) {

        Map<Long, Long> results =
                voteCalculationService.calculateResults(electionId);

        return new ResponseEntity<>(results, HttpStatus.OK);
    }

    @Operation(
        summary = "Get result by ID",
        description = "Retrieves election result using result ID"
    )
    @GetMapping("/{resultId}")
    public ResponseEntity<ResultResponse> getResultById(
            @PathVariable Long resultId) {

        ResultResponse response =
                resultService.getResultById(resultId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
        summary = "Get election details",
        description = "Fetches election details from ElectionService"
    )
    @GetMapping("/election/{electionId}")
    public ResponseEntity<ElectionResponse> getElectionDetails(
            @PathVariable Long electionId) {

        ElectionResponse response =
                electionFetchService.getElectionById(electionId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
        summary = "Get candidate details",
        description = "Fetches candidate details from CandidateService"
    )
    @GetMapping("/candidate/{candidateId}")
    public ResponseEntity<CandidateResponse> getCandidateDetails(
            @PathVariable Long candidateId) {

        CandidateResponse response =
                candidateFetchService.getCandidateById(candidateId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}