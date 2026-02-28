package com.dailycodebuffer.spring_data_jpa.service;

import com.dailycodebuffer.spring_data_jpa.dtos.UserDTO;
import com.dailycodebuffer.spring_data_jpa.entities.User;

public interface UserService {

    UserDTO createUser(UserDTO userDTO);
    UserDTO getUserByEmail(UserDTO userDTO);

    User getUserByEmail(String email);

    UserDTO deleteUser(UserDTO userDTO, String name);

    void deleteUser(String userid);

    UserDTO getUserByID(UserDTO userDTO);

    Object getUserByID(String userId);

    Iterable<UserDTO> getAllUsers();
    UserDTO updateUser(UserDTO userDTO, String userId);



}
