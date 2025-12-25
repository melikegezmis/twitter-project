package com.example.twitter.controller;

import com.example.twitter.dto.request.LoginRequestDto;
import com.example.twitter.dto.response.LoginResponseDto;
import com.example.twitter.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



@WebMvcTest(AuthController.class)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    @WithMockUser
    void createShouldReturn201() throws Exception{

        LoginRequestDto requestDto =
                new LoginRequestDto(
                        "melike",
                        "1234"
                );

        LoginResponseDto responseDto =
                new LoginResponseDto(
                        4L,
                        "melike",
                        "Giriş yapıldı"
                );

        when(authService.login(any(LoginRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.userId").value(4L))
                .andExpect(jsonPath("$.username").value("melike"))
                .andExpect(jsonPath("$.message").value("Giriş yapıldı"));

    }

}
