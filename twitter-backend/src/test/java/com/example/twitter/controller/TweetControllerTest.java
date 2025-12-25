package com.example.twitter.controller;

import com.example.twitter.dto.request.TweetPatchRequestDto;
import com.example.twitter.dto.request.TweetRequestDto;
import com.example.twitter.dto.response.TweetResponseDto;
import com.example.twitter.entity.User;

import com.example.twitter.service.TweetService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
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

@WebMvcTest(TweetController.class)
public class TweetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TweetService tweetService;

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
    void getAllTweetsShouldReturn200() throws Exception {

        when(tweetService.getAllTweets(user))
                .thenReturn(List.of(
                        new TweetResponseDto(
                                1L,
                                "Tweet atıldı",
                                LocalDateTime.now(),
                                4L,
                                "melike",
                                0, 0, 0,
                                false, false
                        )
                ));

        mockMvc.perform(get("/tweets/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].content").value("Tweet atıldı"))
                .andExpect(jsonPath("$[0].userId").value(4L))
                .andExpect(jsonPath("$[0].username").value("melike"))
                .andExpect(jsonPath("$[0].likeCount").value(0))
                .andExpect(jsonPath("$[0].retweetCount").value(0))
                .andExpect(jsonPath("$[0].commentCount").value(0))
                .andExpect(jsonPath("$[0].liked").value(false))
                .andExpect(jsonPath("$[0].retweeted").value(false));
    }


    @Test
    void getAllTweetsOfUserShouldReturn200() throws Exception {

        when(tweetService.getAllTweetsOfUser(user))
                .thenReturn(List.of(
                        new TweetResponseDto(
                                1L,
                                "Tweet atıldı",
                                LocalDateTime.now(),
                                4L,
                                "melike",
                                0, 0, 0,
                                false, false
                        )
                ));

        mockMvc.perform(get("/tweets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].content").value("Tweet atıldı"))
                .andExpect(jsonPath("$[0].userId").value(4L))
                .andExpect(jsonPath("$[0].username").value("melike"))
                .andExpect(jsonPath("$[0].likeCount").value(0))
                .andExpect(jsonPath("$[0].retweetCount").value(0))
                .andExpect(jsonPath("$[0].commentCount").value(0))
                .andExpect(jsonPath("$[0].liked").value(false))
                .andExpect(jsonPath("$[0].retweeted").value(false));
    }


    @Test
    void findByIdShouldReturn200() throws Exception {
        when(tweetService.getTweetById(1L, user))
                .thenReturn(
                        new TweetResponseDto(
                                1L,
                                "Tweet atıldı",
                                LocalDateTime.now(),
                                4L,
                                "melike",
                                0, 0, 0,
                                false, false
                        )
                );

        mockMvc.perform(get("/tweets/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value("Tweet atıldı"))
                .andExpect(jsonPath("$.userId").value(4L))
                .andExpect(jsonPath("$.username").value("melike"))
                .andExpect(jsonPath("$.likeCount").value(0))
                .andExpect(jsonPath("$.retweetCount").value(0))
                .andExpect(jsonPath("$.commentCount").value(0))
                .andExpect(jsonPath("$.liked").value(false))
                .andExpect(jsonPath("$.retweeted").value(false));
    }

    @Test
    void createShouldReturn201() throws Exception {
        TweetRequestDto requestDto =
                new TweetRequestDto(
                        "Tweet atıldı"
                );

        TweetResponseDto responseDto =
                new TweetResponseDto(
                        1L,
                        "Tweet atıldı",
                        LocalDateTime.now(),
                        4L,
                        "melike",
                        0, 0, 0,
                        false, false
                );

        when(tweetService.createTweet(eq(user.getId()), any(TweetRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/tweets")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.content").value("Tweet atıldı"))
                .andExpect(jsonPath("$.userId").value(4L))
                .andExpect(jsonPath("$.username").value("melike"))
                .andExpect(jsonPath("$.likeCount").value(0))
                .andExpect(jsonPath("$.retweetCount").value(0))
                .andExpect(jsonPath("$.commentCount").value(0))
                .andExpect(jsonPath("$.liked").value(false))
                .andExpect(jsonPath("$.retweeted").value(false));
    }


    @Test
    void replaceOrCreateShouldReturn200() throws Exception {
        TweetRequestDto requestDto =
                new TweetRequestDto( "Tweet atılmış");

        TweetResponseDto responseDto =
                new TweetResponseDto(1L,
                        "Tweet atılmış",
                        LocalDateTime.now(),
                        4L,
                        "melike",
                        0, 0, 0,
                        false, false);

        when(tweetService.createOrReplaceTweet(eq(user.getId()), eq(1L), any(TweetRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(put("/tweets/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.content").value("Tweet atılmış"))
                .andExpect(jsonPath("$.userId").value(4L))
                .andExpect(jsonPath("$.username").value("melike"))
                .andExpect(jsonPath("$.likeCount").value(0))
                .andExpect(jsonPath("$.retweetCount").value(0))
                .andExpect(jsonPath("$.commentCount").value(0))
                .andExpect(jsonPath("$.liked").value(false))
                .andExpect(jsonPath("$.retweeted").value(false));
    }


    @Test
    void updateShouldReturn200WhenValidPatchRequest() throws Exception {
        TweetPatchRequestDto patchRequest =
                new TweetPatchRequestDto("Tweet atıldı");

        TweetResponseDto responseDto =
                new TweetResponseDto(1L,
                        "Tweet atıldı",
                        LocalDateTime.now(),
                        4L,
                        "melike",
                        0, 0, 0,
                        false, false);

        when(tweetService.updateTweet(eq(user.getId()), eq(1L) , any(TweetPatchRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(patch("/tweets/{id}", 1L)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patchRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.content").value("Tweet atıldı"))
                .andExpect(jsonPath("$.userId").value(4L))
                .andExpect(jsonPath("$.username").value("melike"))
                .andExpect(jsonPath("$.likeCount").value(0))
                .andExpect(jsonPath("$.retweetCount").value(0))
                .andExpect(jsonPath("$.commentCount").value(0))
                .andExpect(jsonPath("$.liked").value(false))
                .andExpect(jsonPath("$.retweeted").value(false));
    }


    @Test
    void deleteShouldReturn204() throws Exception {
        mockMvc.perform(delete("/tweets/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
}
