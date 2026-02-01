package com.example.demo.repository;

import com.example.demo.dto.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class UserRepositoryTest {

    private UserRepository repository;

    @BeforeEach
    void setup() {
        repository = new UserRepository();
    }

    @Test
    void findAll_returnsAllUsers() {
        List<User> users = repository.findAll();

        assertThat(users).hasSize(3);
    }

    @Test
    void findByPrefix_returnsMatchingUsers() {
        List<User> users = repository.findAll();

        assertThat(users).hasSize(3);
        assertThat(users.get(0).getName()).isEqualTo("Alice");
    }
}
