package com.example.twitter.service;

import com.example.twitter.dto.request.LoginRequestDto;
import com.example.twitter.dto.request.RegisterRequestDto;
import com.example.twitter.dto.response.LoginResponseDto;
import com.example.twitter.dto.response.RegisterResponseDto;

public interface AuthService {

    LoginResponseDto login(LoginRequestDto loginRequestDto);

    RegisterResponseDto register(RegisterRequestDto registerRequestDto);
}
