package com.klef.ms.sdp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.ResultRequest;
import com.klef.ms.sdp.dto.ResultResponse;
import com.klef.ms.sdp.service.ResultService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/results")
@Tag(name = "Result API", description = "APIs for adding and retrieving election results")
public class ResultController
{
    @Autowired
    private ResultService resultService;

    @Operation(
        summary = "Add election result",
        description = "Adds the result for a candidate in an election"
    )
    @PostMapping
    public ResponseEntity<ResultResponse> addResult(
            @Valid @RequestBody ResultRequest resultRequest)
    {
        ResultResponse response = resultService.addResult(resultRequest);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(
        summary = "Get result by ID",
        description = "Retrieves election result using result ID"
    )
    @GetMapping("/{resultId}")
    public ResponseEntity<ResultResponse> getResultById(
            @PathVariable Long resultId)
    {
        ResultResponse response = resultService.getResultById(resultId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}