package com.example.ELMS.service;

import com.example.ELMS.dto.UserRequestDTO;
import com.example.ELMS.dto.UserResponseDTO;
import com.example.ELMS.entity.User;

import java.util.List;

public interface UserService {


    UserResponseDTO  createUser(UserRequestDTO dto);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUser(Long id, UserRequestDTO dto);

    void deleteUser(Long id);
}

