package com.example.twitter.service;

import com.example.twitter.entity.User;
import com.example.twitter.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserDetailsServiceImplTest {

    @Mock
    UserRepository repository;

    @InjectMocks
    UserDetailsServiceImpl service;


    @Test
    void loadUserByUsernameShouldReturnUserDetails(){

        User user = new User();
        user.setId(7L);
        user.setUsername("melike");
        user.setPassword("1234");
        user.setEmail("melike@example.com");

        when(repository.findByUsername("melike")).thenReturn(Optional.of(user));

        UserDetails result = service.loadUserByUsername("melike");

        assertEquals("melike", result.getUsername());
    }
}
