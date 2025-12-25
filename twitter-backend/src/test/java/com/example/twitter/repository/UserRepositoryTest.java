package com.example.twitter.repository;

import com.example.twitter.entity.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class UserRepositoryTest {

    private UserRepository userRepository;

    private User user;

    @Autowired
    public UserRepositoryTest(UserRepository userRepository){
        this.userRepository = userRepository;
    }


    @BeforeEach
    void setUp(){
        user = new User();

        user.setUsername("melike");

        user.setPassword("1234");

        user.setEmail("melike@example.com");

        userRepository.save(user);
    }

    @AfterEach
    void tearDown(){
        userRepository.delete(user);
    }


    @Test
    @DisplayName("findByUsername should return optional user matching given username")
    void findByUsername(){

        User result = userRepository.findByUsername("melike").get();

        assertThat(result).isNotNull();
        assertThat(result.getUsername()).isEqualTo("melike");
    }
}
