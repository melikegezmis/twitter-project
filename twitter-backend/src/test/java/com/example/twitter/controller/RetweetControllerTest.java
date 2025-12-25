package com.example.twitter.controller;

import com.example.twitter.entity.User;
import com.example.twitter.service.RetweetService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(RetweetController.class)
public class RetweetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RetweetService retweetService;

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
    void createShouldReturn201() throws Exception {
        mockMvc.perform(post("/retweets/tweets/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isCreated());

    }


    @Test
    void deleteShouldReturn204() throws Exception {
        mockMvc.perform(delete("/retweets/tweets/{id}", 1L)
                        .with(csrf()))
                .andExpect(status().isNoContent());

    }

}
