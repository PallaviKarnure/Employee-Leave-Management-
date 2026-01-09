package com.example.ELMS.service.impl;

import com.example.ELMS.dto.AuthRequestDTO;
import com.example.ELMS.entity.User;
import com.example.ELMS.repository.UserRepository;
import com.example.ELMS.security.JwtUtil;
import com.example.ELMS.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String login(AuthRequestDTO request) {

        // 1️⃣ Fetch user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password")
                );

        // 2️⃣ Compare password (raw vs encoded)
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        //  Generate JWT token
        return jwtUtil.generateToken(
                user.getEmail(),
                "ROLE_" + user.getRole().name()
        );

    }
}
