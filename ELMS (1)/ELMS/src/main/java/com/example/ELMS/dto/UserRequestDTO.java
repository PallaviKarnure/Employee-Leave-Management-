package com.example.ELMS.dto;

import com.example.ELMS.entity.User;
import com.example.ELMS.enums.Role;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class UserRequestDTO {
    private String userName;
    private String email;
    private String password;
    private Role role;
    private Long managerId;
}
