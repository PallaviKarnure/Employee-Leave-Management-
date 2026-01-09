package com.example.ELMS.service.impl;

import com.example.ELMS.dto.UserRequestDTO;
import com.example.ELMS.dto.UserResponseDTO;
import com.example.ELMS.entity.User;
import com.example.ELMS.repository.UserRepository;
import com.example.ELMS.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


        @Override
        public UserResponseDTO createUser(UserRequestDTO dto) {

            User user = new User();
            user.setUserName(dto.getUserName());
            user.setEmail(dto.getEmail());
            user.setPassword(dto.getPassword());
            user.setRole(dto.getRole());

            // Assign manager ONLY if provided
            if (dto.getManagerId() != null) {
                User manager = userRepository.findById(dto.getManagerId())
                        .orElseThrow(() -> new RuntimeException("Manager not found"));
                user.setManager(manager);
            }

            User saved = userRepository.save(user);

            return mapToResponse(saved);
        }

        @Override
        public List<UserResponseDTO> getAllUsers() {
            return userRepository.findAll()
                    .stream()
                    .map(this::mapToResponse)
                    .toList();
        }

        @Override
        public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {

            User existing = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            existing.setUserName(dto.getUserName());
            existing.setEmail(dto.getEmail());
            existing.setRole(dto.getRole());


            return mapToResponse(userRepository.save(existing));
        }

        @Override
        public void deleteUser(Long id) {
            userRepository.deleteById(id);
        }

        //  Entity → DTO mapper
        private UserResponseDTO mapToResponse(User user) {
            UserResponseDTO dto = new UserResponseDTO();
            dto.setUserId(user.getUserId());
            dto.setUserName(user.getUserName());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());
            return dto;
        }
    }