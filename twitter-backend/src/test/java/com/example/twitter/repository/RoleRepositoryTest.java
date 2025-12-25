package com.example.twitter.repository;

import com.example.twitter.entity.Role;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
public class RoleRepositoryTest {

    private RoleRepository roleRepository;

    private Role role;

    @Autowired
    public RoleRepositoryTest(RoleRepository roleRepository){
        this.roleRepository = roleRepository;
    }



    @BeforeEach
    void setUp(){
        role = new Role();

        role.setAuthority("ROLE_USER");

        roleRepository.save(role);
    }


    @AfterEach
    void tearDown(){
        roleRepository.delete(role);

    }

    @Test
    @DisplayName("getRoleByAuthority should return roles matching given authority")
    void getRoleByAuthority(){

        Role result = roleRepository.getRoleByAuthority("ROLE_USER");


        assertThat(result).isNotNull();
        assertThat(result.getAuthority()).isEqualTo("ROLE_USER");
    }
}
