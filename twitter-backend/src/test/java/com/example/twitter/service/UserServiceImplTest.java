package com.example.twitter.service;

import com.example.twitter.dto.request.UserRequestDto;
import com.example.twitter.dto.response.UserResponseDto;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.mapper.UserMapper;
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
public class UserServiceImplTest {

    @Mock
    UserRepository repository;

    @Mock
    UserMapper mapper;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    UserServiceImpl service;


    @Test
    void createUserShouldReturnUserResponseDto(){

        User entity = new User();
        entity.setUsername("melike");
        entity.setPassword("1234");
        entity.setEmail("melike@example.com");

        User savedEntity = new User();
        savedEntity.setId(7L);
        savedEntity.setUsername("melike");
        savedEntity.setPassword("1234");
        savedEntity.setEmail("melike@example.com");

        UserRequestDto requestDto = new UserRequestDto(
          "melike",
          "1234",
          "melike@example.com"
        );

        String encoder = passwordEncoder.encode("1234");

        UserResponseDto responseDto = new UserResponseDto(
                7L,
                "melike",
                "melike@example.com"
        );


        when(passwordEncoder.encode("1234")).thenReturn(encoder);
        when(mapper.toEntity(requestDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(savedEntity);
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        UserResponseDto result = service.createUser(requestDto);

        assertEquals(7L, result.id());
        assertEquals("melike", result.username());
        assertEquals("melike@example.com", result.email());
        verify(repository).save(entity);
    }


    @Test
    void getUserByIdShouldReturnUserResponseDto(){

        User user = new User();
        user.setId(7L);
        user.setUsername("melike");
        user.setPassword("1234");
        user.setEmail("melike@example.com");

        UserResponseDto responseDto = new UserResponseDto(
                7L,
                "melike",
                "melike@example.com"
        );


        when(repository.findById(7L)).thenReturn(Optional.of(user));
        when(mapper.toResponseDto(user)).thenReturn(responseDto);


        UserResponseDto result = service.getUserById(user.getId());

        assertEquals(7L, result.id());
        assertEquals("melike", result.username());
        assertEquals("melike@example.com", result.email());
    }


    @Test
    void deleteUserWhenNotExistsShouldThrowException(){
        when(repository.findById(7L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
                () -> service.deleteUser(7L));

    }
}
