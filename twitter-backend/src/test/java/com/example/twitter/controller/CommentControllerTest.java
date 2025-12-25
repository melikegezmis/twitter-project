package com.example.twitter.controller;

import com.example.twitter.dto.request.CommentRequestDto;
import com.example.twitter.dto.response.CommentResponseDto;
import com.example.twitter.entity.User;
import com.example.twitter.service.CommentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CommentController.class)
public class CommentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CommentService commentService;

    @Autowired
    private ObjectMapper objectMapper;

    private User user;


    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(4L);
        user.setUsername("melike");

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        user,
                        null,
                        List.of(new SimpleGrantedAuthority("USER"))
                );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }



    @Test
    void getAllCommentsOfTweetShouldReturn200() throws Exception {

        when(commentService.getAllCommentsOfTweet(1L))
                .thenReturn(List.of(
                        new CommentResponseDto(
                                1L,
                                "Comment atıldı",
                                LocalDateTime.now(),
                                4L,
                                "melike"
                        )
                ));

        mockMvc.perform(get("/comments/tweets/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].content").value("Comment atıldı"))
                .andExpect(jsonPath("$[0].userId").value(4L))
                .andExpect(jsonPath("$[0].username").value("melike"));
    }


    @Test
    void createShouldReturn201() throws Exception {
        CommentRequestDto requestDto =
                new CommentRequestDto(
                        "Comment atıldı"
                );

        CommentResponseDto responseDto =
                new CommentResponseDto(
                        1L,
                        "Comment atıldı",
                        LocalDateTime.now(),
                        4L,
                        "melike"
                );

        when(commentService.addComment(eq(user.getId()),eq(1L), any(CommentRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/comments/tweets/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.content").value("Comment atıldı"))
                .andExpect(jsonPath("$.userId").value(4L))
                .andExpect(jsonPath("$.username").value("melike"));
    }


    @Test
    void deleteShouldReturn204() throws Exception {
        mockMvc.perform(delete("/comments/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }


    @Test
    void replaceOrCreateShouldReturn200() throws Exception {
        CommentRequestDto requestDto =
                new CommentRequestDto( "Comment atıldı");

        CommentResponseDto responseDto =
                new CommentResponseDto(1L,
                        "Comment atıldı",
                        LocalDateTime.now(),
                        4L,
                        "melike"
                );

        when(commentService.createOrReplaceComment(eq(user.getId()), eq(1L), any(CommentRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(put("/comments/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.content").value("Comment atıldı"))
                .andExpect(jsonPath("$.userId").value(4L))
                .andExpect(jsonPath("$.username").value("melike"));
    }
}
