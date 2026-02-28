package com.dailycodebuffer.spring_data_jpa.service;

import com.dailycodebuffer.spring_data_jpa.dtos.UserDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl  implements AuthService {
    private final UserService userService;

    @Override
    public UserDTO registerUser(UserDTO userDTO) {
        UserDTO userDto1=userService.createUser(userDTO);
        return userDto1;
    }

    @Override
    public UserDTO loginUser(UserDTO userDTO) {
        return null;
    }
}
