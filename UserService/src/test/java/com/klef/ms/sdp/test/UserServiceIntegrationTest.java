package com.klef.ms.sdp.test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.UserRequest;
import com.klef.ms.sdp.dto.UserResponse;
import com.klef.ms.sdp.configuration.SecurityConfig;
import com.klef.ms.sdp.exception.ResourceNotFoundException;
import com.klef.ms.sdp.exception.UnauthorizedException;
import com.klef.ms.sdp.security.JwtFilter;
import com.klef.ms.sdp.security.JwtUtil;
import com.klef.ms.sdp.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.core.userdetails.User;

@WebMvcTest(com.klef.ms.sdp.controller.UserController.class)
@Import({SecurityConfig.class, JwtFilter.class})
class UserServiceIntegrationTest {
    private final MockMvc mockMvc;
    @MockitoBean private UserService service;
    @MockitoBean private JwtUtil jwtUtil;

    @Autowired
    UserServiceIntegrationTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test void TestCase1_homeEndpointIsPublic() throws Exception {
        mockMvc.perform(get("/user/")).andExpect(status().isOk());
    }

    @Test void TestCase2_testEndpointReturnsMessage() throws Exception {
        mockMvc.perform(get("/user/test").servletPath("/user/test")).andExpect(status().isOk());
    }

    @Test void TestCase3_registrationReturnsCreatedUser() throws Exception {
        when(service.saveUser(any(UserRequest.class))).thenReturn(UserResponse.builder()
                .id(1L).name("Asha Rao").email("asha@example.com").contact("9876543210").role("VOTER").build());
        mockMvc.perform(post("/user/add").servletPath("/user/add").contentType("application/json")
                .content("{\"name\":\"Asha Rao\",\"email\":\"asha@example.com\",\"password\":\"secret\",\"contact\":\"9876543210\",\"role\":\"VOTER\"}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(1));
    }

    @Test void TestCase4_invalidRegistrationIsRejected() throws Exception {
        mockMvc.perform(post("/user/add").servletPath("/user/add").contentType("application/json")
                .content("{\"name\":\"\",\"email\":\"bad\",\"password\":\"secret\",\"contact\":\"123\",\"role\":\"VOTER\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test void TestCase5_loginReturnsToken() throws Exception {
        when(service.userLogin(any(LoginRequest.class))).thenReturn(UserResponse.builder()
                .id(1L).email("asha@example.com").role("VOTER").token("test-token").build());
        mockMvc.perform(post("/user/login").servletPath("/user/login").contentType("application/json")
                .content("{\"email\":\"asha@example.com\",\"password\":\"secret\"}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.token").value("test-token"));
    }

    @Test void TestCase6_protectedEndpointRejectsMissingJwt() throws Exception {
        mockMvc.perform(get("/user/display/1")).andExpect(status().isUnauthorized());
    }

    @Test void TestCase7_loginWithInvalidCredentialsReturnsUnauthorized() throws Exception {
        when(service.userLogin(any(LoginRequest.class))).thenThrow(new UnauthorizedException("Invalid Email or Password"));
        mockMvc.perform(post("/user/login").servletPath("/user/login").contentType("application/json")
                .content("{\"email\":\"asha@example.com\",\"password\":\"wrong\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test void TestCase8_missingUserReturnsNotFound() throws Exception {
        when(service.getUserById(999L)).thenThrow(new ResourceNotFoundException("User not found with id : 999"));
        when(jwtUtil.extractUsername("valid-test-token")).thenReturn("asha@example.com");
        when(service.loadUserByUsername("asha@example.com")).thenReturn(User.withUsername("asha@example.com")
                .password("unused").authorities("ROLE_ADMIN").build());
        when(jwtUtil.validateToken(org.mockito.ArgumentMatchers.eq("valid-test-token"), any())).thenReturn(true);
        mockMvc.perform(get("/user/display/999").servletPath("/user/display/999")
                .header("Authorization", "Bearer valid-test-token"))
                .andExpect(status().isNotFound());
    }
}
