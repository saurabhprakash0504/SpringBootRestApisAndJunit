
package com.example.demo.service;

import com.example.demo.dto.User;
import com.example.demo.dto.UserDto;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserDto> getUsers() {
        return repository.findAll()
                .stream()
                .map(UserMapper::toDto)
                .toList();
    }

    // ✅ NEW METHOD
    public UserDto getUserByName(String name) {
        User user = repository.findByName(name);
        return UserMapper.toDto(user);
    }
}
