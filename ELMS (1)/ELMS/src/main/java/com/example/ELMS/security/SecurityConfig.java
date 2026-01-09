package com.example.ELMS.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

  //  @Bean
   // public SecurityFilterChain filterChain(HttpSecurity http)
     //       throws Exception {

//        http.csrf(csrf->csrf.disable())
//                .sessionManagement(session ->
//                        session.sessionCreationPolicy(
//                                SessionCreationPolicy.STATELESS))
//
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers(
//                                "/api/auth/**",
//                                "/v3/api-docs/**",
//                                "/swagger-ui/**",
//                                "/swagger-ui.html"
//                                ,"/api/auth/createUser"
//                        ).permitAll()
//
//                        .requestMatchers("/api/users/**")
//                        .hasRole("ADMIN")
//
//                        .requestMatchers("/api/leaves/team/**",
//                                "/api/leaves/*/status/**")
//                        .hasRole("MANAGER")
//
//                        .requestMatchers("/api/leaves/apply/**",
//                                "/api/leaves/my/**")
//                        .hasRole("EMPLOYEE")
//
//                        .anyRequest().authenticated()
//                )
//
//                .addFilterBefore(jwtFilter,
//                        UsernamePasswordAuthenticationFilter.class);
//
//        return http.build();
//    }
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf(csrf->csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .anyRequest().permitAll()   // ✅ allow all URLs
            );

    return http.build();
}

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}






