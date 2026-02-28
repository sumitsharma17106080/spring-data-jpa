package com.dailycodebuffer.spring_data_jpa.service;
import com.dailycodebuffer.spring_data_jpa.dtos.UserDTO;
import com.dailycodebuffer.spring_data_jpa.entities.Provider;
import com.dailycodebuffer.spring_data_jpa.entities.User;
import com.dailycodebuffer.spring_data_jpa.exception.ResourceNotFoundException;
import com.dailycodebuffer.spring_data_jpa.helper.UserHelper;
import com.dailycodebuffer.spring_data_jpa.repository.UserRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public UserDTO createUser(UserDTO userDTO) {
        if(userDTO.getEmail()==null || userDTO.getEmail().isBlank()){
            throw new IllegalArgumentException("Email is required");
        }
        if(userRepo.existsByEmail(userDTO.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }

        User user = modelMapper.map(userDTO, User.class);
        user.setProvider(userDTO.getProvider()!=null ? userDTO.getProvider() : Provider.LOCAL);
        User saved= userRepo.save(user);
        return modelMapper.map( saved, UserDTO.class);
    }

    @Override
    public UserDTO getUserByEmail(UserDTO userDTO) {
        return null;
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO, String userId) {
        UUID uuid = UserHelper.preseUUID(userId);
        User existingUser =userRepo.findById(uuid).orElseThrow(() -> new ResourceNotFoundException("update the user id not found "));
        if(userDTO.getName()!=null)
            existingUser.setName( userDTO.getName() );
            if(userDTO.getEmail()!=null)
                existingUser.setEmail( userDTO.getEmail() );
                if(userDTO.getProvider()!=null)
                    existingUser.setProvider(userDTO.getProvider());
                    if(userDTO.getPassword()!=null)
                      existingUser.setPassword( userDTO.getPassword() );
                    existingUser.setEnabled( userDTO.isEnabled() );
                User updated=  userRepo.save(existingUser);
                return modelMapper.map( updated, UserDTO.class);
    }

    @Override
    public User getUserByEmail(String email) {
       User user= userRepo.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("User not found with email id: "));
        return user;
    }

    @Override
    public UserDTO deleteUser(UserDTO userDTO, String name) {
        return null;
    }

    @Override
    public void deleteUser(String userId) {
        UUID user= UserHelper.preseUUID(userId);
        User u=userRepo.findById(user).orElseThrow(()->new ResourceNotFoundException("User not found with id: "));
        userRepo.delete(u);
    }

    @Override
    public UserDTO getUserByID(UserDTO userDTO) {
        return null;
    }

    @Override
    public UserDTO getUserByID(String userId) {
        User user1=userRepo.findById(UserHelper.preseUUID(userId)).orElseThrow(()->new ResourceNotFoundException("User not found with id: "));
        return modelMapper.map(user1, UserDTO.class);

    }

    @Override
    @Transactional
    public Iterable<UserDTO> getAllUsers() {

        return userRepo.findAll().stream().map(user->modelMapper.map(user, UserDTO.class)).toList();
    }
}
