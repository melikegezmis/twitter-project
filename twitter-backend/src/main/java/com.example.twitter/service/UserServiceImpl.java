package com.example.twitter.service;

import com.example.twitter.dto.request.UserRequestDto;
import com.example.twitter.dto.response.UserResponseDto;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.mapper.UserMapper;
import com.example.twitter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final UserMapper userMapper;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {

        String encoderPasword = passwordEncoder.encode(userRequestDto.password());

        User user = userMapper.toEntity(userRequestDto);

        user.setPassword(encoderPasword);

        User savedUser = userRepository.save(user);

        return userMapper.toResponseDto(savedUser);
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);

        if(optionalUser.isPresent()){
            User user = optionalUser.get();

            return userMapper.toResponseDto(user);
        }

        throw new UserNotFoundException("User not found with id: " + id);

    }

    @Override
    public void deleteUser(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);

        if(optionalUser.isPresent()){
            User user = optionalUser.get();
            userRepository.delete(user);
        } else {
            throw new UserNotFoundException("User not found with id: " + id);
        }
    }
}
