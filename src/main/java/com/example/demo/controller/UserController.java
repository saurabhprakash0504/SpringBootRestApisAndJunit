
package com.example.demo.controller;

import com.example.demo.service.UserService;
import com.example.demo.dto.UserDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/users")
    public List<UserDto> users() {
        return service.getUsers();
    }

    @GetMapping("/users/search")
    public UserDto getUserByName(@RequestParam String name) {
        return service.getUserByName(name);
    }
}
