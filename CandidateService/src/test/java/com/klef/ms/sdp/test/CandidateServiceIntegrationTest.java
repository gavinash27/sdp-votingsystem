package com.klef.ms.sdp.test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.klef.ms.sdp.configuration.SecurityConfig;
import com.klef.ms.sdp.controller.CandidateController;
import com.klef.ms.sdp.dto.CandidateRequest;
import com.klef.ms.sdp.dto.CandidateResponse;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.security.JwtFilter;
import com.klef.ms.sdp.security.JwtUtil;
import com.klef.ms.sdp.service.CandidateService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CandidateController.class)
@Import({SecurityConfig.class, JwtFilter.class})
class CandidateServiceIntegrationTest {
    private final MockMvc mockMvc;

    @MockitoBean private CandidateService service;
    @MockitoBean private JwtUtil jwtUtil;

    @Autowired
    CandidateServiceIntegrationTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void TestCase1_candidateEndpointRejectsMissingJwt() throws Exception {
        mockMvc.perform(get("/candidate/display/1"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void TestCase2_adminCanCreateCandidate() throws Exception {
        mockAdminToken();
        when(service.saveCandidate(any(CandidateRequest.class))).thenReturn(
                CandidateResponse.builder().candidateId(3L).electionId(8L)
                        .name("Jordan Lee").description("Independent candidate").build());

        mockMvc.perform(post("/candidate/add")
                        .header("Authorization", "Bearer admin-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userId\":4,\"electionId\":8,\"name\":\"Jordan Lee\",\"description\":\"Independent candidate\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.candidateId").value(3))
                .andExpect(jsonPath("$.name").value("Jordan Lee"));
    }

    @Test
    void TestCase3_voterCanRetrieveCandidate() throws Exception {
        mockVoterToken();
        when(service.getCandidateById(3L)).thenReturn(CandidateResponse.builder()
                .candidateId(3L).electionId(8L).name("Jordan Lee").build());

        mockMvc.perform(get("/candidate/display/3")
                        .header("Authorization", "Bearer voter-token"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.candidateId").value(3));
    }

    @Test
    void TestCase4_missingCandidateReturnsNotFound() throws Exception {
        mockVoterToken();
        when(service.getCandidateById(999L)).thenThrow(
                new ResourceNotFoundException("Candidate not found with id : 999"));

        mockMvc.perform(get("/candidate/display/999")
                        .header("Authorization", "Bearer voter-token"))
                .andExpect(status().isNotFound());
    }

    private void mockAdminToken() {
        when(jwtUtil.validateToken("admin-token")).thenReturn(true);
        when(jwtUtil.extractUsername("admin-token")).thenReturn("admin@example.com");
        when(jwtUtil.extractRole("admin-token")).thenReturn("ROLE_ADMIN");
    }

    private void mockVoterToken() {
        when(jwtUtil.validateToken("voter-token")).thenReturn(true);
        when(jwtUtil.extractUsername("voter-token")).thenReturn("voter@example.com");
        when(jwtUtil.extractRole("voter-token")).thenReturn("ROLE_VOTER");
    }
}
