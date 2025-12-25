package com.example.twitter.controller;

import com.example.twitter.dto.request.LoginRequestDto;
import com.example.twitter.dto.request.RegisterRequestDto;
import com.example.twitter.dto.response.LoginResponseDto;
import com.example.twitter.dto.response.RegisterResponseDto;
import com.example.twitter.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private final AuthService authService;

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.CREATED)
    public LoginResponseDto login(@Validated @RequestBody LoginRequestDto loginRequestDto){
        return authService.login(loginRequestDto);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponseDto register(@Validated @RequestBody RegisterRequestDto registerRequestDto){

        return authService.register(registerRequestDto);
    }
}
