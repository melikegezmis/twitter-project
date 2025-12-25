package com.example.twitter.service;

import com.example.twitter.dto.request.LoginRequestDto;
import com.example.twitter.dto.request.RegisterRequestDto;
import com.example.twitter.dto.response.LoginResponseDto;
import com.example.twitter.dto.response.RegisterResponseDto;
import com.example.twitter.entity.Role;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.PasswordNotMatchException;
import com.example.twitter.exceptions.UserAlreadyRegisteredException;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.repository.RoleRepository;
import com.example.twitter.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleRepository roleRepository;



    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Optional<User> optionalUser = userRepository.findByUsername(loginRequestDto.username());

        if(!optionalUser.isPresent()){
            throw new UserNotFoundException("Bu username'e ait kullanıcı bulunamadı, username : "
                    +loginRequestDto.username());
        }

        if(!passwordEncoder.matches(loginRequestDto.password(), optionalUser.get().getPassword())){
            throw new PasswordNotMatchException("Hatalı şifre girildi!");
        }

        return new LoginResponseDto(
                optionalUser.get().getId(),
                optionalUser.get().getUsername(),
                "Giriş başarılı"
        );
    }

    @Override
    public RegisterResponseDto register(RegisterRequestDto registerRequestDto) {

        Optional<User> optionalUser = userRepository.findByUsername(registerRequestDto.username());

        if(optionalUser.isPresent())
            throw new UserAlreadyRegisteredException("Email already registered!");

        String encodedPassword = passwordEncoder.encode(registerRequestDto.password());

        Role userRole = roleRepository.getRoleByAuthority("USER");

        User user = new User();
        user.setPassword(encodedPassword);
        user.setEmail(registerRequestDto.email());
        user.setUsername(registerRequestDto.username());
        user.setRoles(Set.of(userRole));

        userRepository.save(user);

        return new RegisterResponseDto(registerRequestDto.username(), "Kullanici basariyla kaydedildi.");
    }
}
