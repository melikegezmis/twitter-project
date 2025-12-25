package com.example.twitter.service;

import com.example.twitter.dto.request.LoginRequestDto;
import com.example.twitter.dto.response.LoginResponseDto;
import com.example.twitter.entity.User;
import com.example.twitter.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceImplTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private AuthServiceImpl service;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Test
    void loginShouldReturnLoginResponseDto(){
        User user = new User();
        user.setId(4L);
        user.setUsername("melike");
        user.setPassword("1234");
        user.setEmail("melike@example.com");

        LoginRequestDto requestDto =
                new LoginRequestDto("melike", "1234");

        LoginResponseDto responseDto =
                new LoginResponseDto(4L, "melike", "Giriş başarılı");

        when(repository.findByUsername("melike")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("1234", user.getPassword()))
                .thenReturn(true);


        LoginResponseDto result = service.login(requestDto);

        assertEquals("melike", result.username());
        assertEquals(4L, result.userId());
        assertEquals("Giriş başarılı", result.message());
    }

}
