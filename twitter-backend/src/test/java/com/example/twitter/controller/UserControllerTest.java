package com.example.twitter.controller;

import com.example.twitter.dto.request.UserRequestDto;
import com.example.twitter.dto.response.UserResponseDto;
import com.example.twitter.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    @WithMockUser
    void getUserByIdShouldReturn200() throws Exception {
        when(userService.getUserById(1L))
                .thenReturn(new UserResponseDto(1L, "melike","example@mail.com"));

        mockMvc.perform(get("/users/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("melike"));
    }


    @Test
    @WithMockUser
    void createShouldReturn201() throws Exception {
        UserRequestDto requestDto =
                new UserRequestDto("melike", "abcd","melike@example.com");

        UserResponseDto responseDto =
                new UserResponseDto(5L, "melike","melike@example.com");

        when(userService.createUser(any(UserRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/users")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("5"))
                .andExpect(jsonPath("$.username").value("melike"))
                .andExpect(jsonPath("$.email").value("melike@example.com"));
    }


    @Test
    @WithMockUser
    void deleteShouldReturn204() throws Exception {
        mockMvc.perform(delete("/users/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
}
