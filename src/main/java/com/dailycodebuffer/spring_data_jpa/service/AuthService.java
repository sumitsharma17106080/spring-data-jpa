package com.dailycodebuffer.spring_data_jpa.service;

import com.dailycodebuffer.spring_data_jpa.dtos.UserDTO;

public interface AuthService {
    UserDTO registerUser(UserDTO userDTO);
    UserDTO loginUser(UserDTO userDTO);
}
