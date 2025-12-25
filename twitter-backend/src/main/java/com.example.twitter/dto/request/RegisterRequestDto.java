package com.example.twitter.dto.request;

public record RegisterRequestDto(
        String email,
        String username,
        String password
) {
}
