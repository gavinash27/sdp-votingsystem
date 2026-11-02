package com.klef.ms.sdp.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.dto.ElectionRequest;
import com.klef.ms.sdp.dto.ElectionResponse;
import com.klef.ms.sdp.service.ElectionService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/election")
public class ElectionController 
{
    private final ElectionService service;


    private final String port;

    public ElectionController(ElectionService service,
            @Value("${server.port}") String port) {
        this.service = service;
        this.port = port;
    }


    @GetMapping("/")
    public String home()
    {
        return "CivicVote Election Service";
    }


    @GetMapping("/instance")
    public String instance()
    {
        return "Election Service instance running on port: "
                + port;
    }


    @PostMapping("/add")
    public ResponseEntity<ElectionResponse>
    saveElection(
            @Valid @RequestBody ElectionRequest request)
    {
        return new ResponseEntity<>(
                service.saveElection(request),
                HttpStatus.CREATED
        );
    }


    @GetMapping("/displayall")
    public ResponseEntity<List<ElectionResponse>>
    getAllElections()
    {
        System.out.println(
            "Election Service instance running on port: "
            + port
        );

        return ResponseEntity.ok(
                service.getAllElections()
        );
    }
    
  

    @GetMapping("/display/{id}")
    public ResponseEntity<ElectionResponse>
    getElectionById(
            @PathVariable Long id)
    {
        return ResponseEntity.ok(
                service.getElectionById(id)
        );
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<ElectionResponse>
    updateElection(
            @PathVariable Long id,
            @Valid @RequestBody ElectionRequest request)
    {
        return ResponseEntity.ok(
                service.updateElection(
                    id,
                    request
                )
        );
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String>
    deleteElection(
            @PathVariable Long id)
    {
        service.deleteElection(id);

        return ResponseEntity.ok(
                "Election deleted successfully."
        );
    }
}
