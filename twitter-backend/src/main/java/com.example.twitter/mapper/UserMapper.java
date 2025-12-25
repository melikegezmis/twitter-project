package com.example.twitter.mapper;

import com.example.twitter.dto.request.UserRequestDto;
import com.example.twitter.dto.response.UserResponseDto;
import com.example.twitter.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequestDto userRequestDto){
        User user = new User();

        user.setUsername(userRequestDto.username());
        user.setPassword(userRequestDto.password());
        user.setEmail(userRequestDto.email());

        return user;
    }

    public UserResponseDto toResponseDto(User user){
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }
}
