
package com.example.demo.mapper;

import com.example.demo.dto.User;
import com.example.demo.dto.UserDto;

public class UserMapper {

    public static UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getName());
    }
}
