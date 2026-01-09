package com.example.ELMS.controller;

import com.example.ELMS.dto.ApiResponse;
import com.example.ELMS.dto.AuthRequestDTO;
//import com.example.ELMS.dto.AuthResponseDTO;
import com.example.ELMS.security.CustomUserDetailsService;
import com.example.ELMS.security.JwtUtil;
import com.example.ELMS.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    private static final Logger LOGGER = LogManager.getLogger(AuthController.class);
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody AuthRequestDTO request) {
        LOGGER.info("Entering login method");

        String token = authService.login(request);
        return ResponseEntity.ok(token);
    }
}
