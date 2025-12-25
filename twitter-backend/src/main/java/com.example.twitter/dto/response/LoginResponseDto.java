package com.example.twitter.dto.response;

public record LoginResponseDto(
        Long userId,
        String username,
        String message
){
}
