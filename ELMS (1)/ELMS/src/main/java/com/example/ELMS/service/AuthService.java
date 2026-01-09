package com.example.ELMS.service;

import com.example.ELMS.dto.AuthRequestDTO;

public interface AuthService {

    String login(AuthRequestDTO request);
}
