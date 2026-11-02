package com.klef.ms.sdp.test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.klef.ms.sdp.dto.ElectionRequest;
import com.klef.ms.sdp.dto.ElectionResponse;
import com.klef.ms.sdp.controller.ElectionController;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.service.ElectionService;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ElectionController.class)
class ElectionServiceIntegrationTest {
    private final MockMvc mockMvc;
    @MockitoBean private ElectionService service;
    private static final ElectionResponse ELECTION = ElectionResponse.builder().electionId(1L)
            .title("Local Election").startDate(LocalDateTime.parse("2030-01-01T09:00:00"))
            .endDate(LocalDateTime.parse("2030-01-02T18:00:00")).status("UPCOMING").createdBy(7L).build();

    @Autowired
    ElectionServiceIntegrationTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test void TestCase1_homeEndpointIsAvailable() throws Exception {
        mockMvc.perform(get("/election/")).andExpect(status().isOk());
    }

    @Test void TestCase2_createElectionReturnsCreatedResource() throws Exception {
        when(service.saveElection(any(ElectionRequest.class))).thenReturn(ELECTION);
        mockMvc.perform(post("/election/add").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Local Election\",\"startDate\":\"2030-01-01T09:00:00\",\"endDate\":\"2030-01-02T18:00:00\",\"createdBy\":7}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.electionId").value(1));
    }

    @Test void TestCase3_listElectionsReturnsResources() throws Exception {
        when(service.getAllElections()).thenReturn(List.of(ELECTION));
        mockMvc.perform(get("/election/displayall")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Local Election"));
    }

    @Test void TestCase4_getElectionByIdReturnsResource() throws Exception {
        when(service.getElectionById(1L)).thenReturn(ELECTION);
        mockMvc.perform(get("/election/display/1")).andExpect(status().isOk())
                .andExpect(jsonPath("$.electionId").value(1));
    }

    @Test void TestCase5_updateElectionReturnsUpdatedResource() throws Exception {
        when(service.updateElection(org.mockito.ArgumentMatchers.eq(1L), any(ElectionRequest.class))).thenReturn(ELECTION);
        mockMvc.perform(put("/election/update/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Local Election\",\"startDate\":\"2030-01-01T09:00:00\",\"endDate\":\"2030-01-02T18:00:00\",\"createdBy\":7}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.title").value("Local Election"));
    }

    @Test void TestCase6_deleteElectionSucceeds() throws Exception {
        mockMvc.perform(delete("/election/delete/1")).andExpect(status().isOk());
    }

    @Test void TestCase7_missingElectionReturnsNotFound() throws Exception {
        when(service.getElectionById(999L)).thenThrow(new ResourceNotFoundException("Election not found with id : 999"));
        mockMvc.perform(get("/election/display/999")).andExpect(status().isNotFound());
    }
}
