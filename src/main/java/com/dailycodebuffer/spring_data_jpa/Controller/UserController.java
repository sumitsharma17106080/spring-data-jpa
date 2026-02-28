package com.dailycodebuffer.spring_data_jpa.Controller;

import com.dailycodebuffer.spring_data_jpa.dtos.UserDTO;
import com.dailycodebuffer.spring_data_jpa.entities.User;
import com.dailycodebuffer.spring_data_jpa.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/users")
@AllArgsConstructor
public class UserController {


    @Autowired
    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserDTO> createByUser(@RequestBody UserDTO userDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userDTO));
    }

    @GetMapping("/get")
    public ResponseEntity<Iterable<UserDTO>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());

    }
    //get user email
    @GetMapping("/email/{email}")
   public ResponseEntity<User> getUserByEmail(@PathVariable("email") String email){
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDTO> updateUser(@RequestBody UserDTO userDTO, @PathVariable("userId") String userId){
        return ResponseEntity.ok(( userService.updateUser(userDTO,userId)));
    }
    @DeleteMapping("{userId}")
    public void deleteUser(@PathVariable("userId") String userId){
        userService.deleteUser(userId);

    }

}
