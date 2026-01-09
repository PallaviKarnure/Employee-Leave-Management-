package com.example.ELMS.controller;

import com.example.ELMS.dto.UserRequestDTO;
import com.example.ELMS.dto.UserResponseDTO;
import com.example.ELMS.entity.User;
import com.example.ELMS.service.LeaveService;
import com.example.ELMS.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final LeaveService leaveService;
    private final UserService userService;


    //  Admin → Create user
    @PostMapping("/createUser")
    public UserResponseDTO  createUser(@RequestBody UserRequestDTO dto) {
        return userService.createUser(dto);
    }

    // Admin → View all users
    @GetMapping("/getAllUsers")
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    //  Admin → Update user
    @PutMapping("/updateUser/{id}")
    public UserResponseDTO updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDTO dto) {

        return userService.updateUser(id, dto);
    }

    // Admin → Delete user
    @DeleteMapping("/deleteUser/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

}
