package com.klef.ms.sdp;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.klef.ms.sdp.controller.VotingController;
import com.klef.ms.sdp.dto.VoteRequest;
import com.klef.ms.sdp.dto.VoteResponse;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.service.VoteService;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(VotingController.class)
class VotingServiceIntegrationTest {
    private final MockMvc mockMvc;

    @MockitoBean private VoteService voteService;

    @Autowired
    VotingServiceIntegrationTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void TestCase1_homeEndpointReturnsServiceMessage() throws Exception {
        mockMvc.perform(get("/voting/"))
                .andExpect(status().isOk());
    }

    @Test
    void TestCase2_castVoteReturnsCreatedVote() throws Exception {
        VoteResponse response = new VoteResponse();
        response.setVoteId(11L);
        response.setUserId(2L);
        response.setElectionId(8L);
        response.setCandidateId(3L);
        response.setVotedAt(LocalDateTime.parse("2030-01-01T10:00:00"));
        response.setMessage("Vote cast successfully");
        when(voteService.castVote(any(VoteRequest.class))).thenReturn(response);

        mockMvc.perform(post("/voting").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userId\":2,\"electionId\":8,\"candidateId\":3}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.voteId").value(11))
                .andExpect(jsonPath("$.message").value("Vote cast successfully"));
    }

    @Test
    void TestCase3_getVoteReturnsVoteDetails() throws Exception {
        VoteResponse response = new VoteResponse();
        response.setVoteId(11L);
        response.setUserId(2L);
        response.setElectionId(8L);
        response.setCandidateId(3L);
        when(voteService.getVoteById(11L)).thenReturn(response);

        mockMvc.perform(get("/voting/11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.candidateId").value(3));
    }

    @Test
    void TestCase4_missingVoteReturnsNotFound() throws Exception {
        when(voteService.getVoteById(999L)).thenThrow(
                new ResourceNotFoundException("Vote not found with id: 999"));

        mockMvc.perform(get("/voting/999"))
                .andExpect(status().isNotFound());
    }
}
