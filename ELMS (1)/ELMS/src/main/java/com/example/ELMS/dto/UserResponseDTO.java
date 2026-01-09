package com.example.ELMS.dto;

import com.example.ELMS.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private Long userId;
    private String userName;
    private String email;
    private Role role;
    private Long managerId;


}
