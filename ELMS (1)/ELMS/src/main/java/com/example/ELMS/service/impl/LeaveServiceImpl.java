package com.example.ELMS.service.impl;

import com.example.ELMS.dto.LeaveRequestDTO;
import com.example.ELMS.dto.LeaveResponseDTO;
import com.example.ELMS.entity.LeaveRequest;
import com.example.ELMS.entity.User;
import com.example.ELMS.enums.Status;
import com.example.ELMS.repository.LeaveRequestRepository;
import com.example.ELMS.repository.UserRepository;
import com.example.ELMS.service.LeaveService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRequestRepository leaveRepo;
    private final UserRepository userRepo;

    @Override
    public LeaveResponseDTO applyLeave(Long userId, LeaveRequestDTO dto) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LeaveRequest leave = new LeaveRequest();
        leave.setUser(user);
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setReason(dto.getReason());
        leave.setStatus(Status.PENDING);
        leave.setAppliedAt(LocalDateTime.now());

        LeaveRequest saved = leaveRepo.save(leave);

        return mapToResponse(saved);
    }

    @Override
    public List<LeaveResponseDTO> getMyLeaves(Long userId) {
        return leaveRepo.findByUser_UserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<LeaveResponseDTO> getTeamLeaves(Long managerId) {
        return leaveRepo.findByUser_Manager_UserId(managerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    public LeaveResponseDTO approveOrReject(Long leaveId, Status status) {

        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(status);
        leave.setUpdatedAt(LocalDateTime.now());

        return mapToResponse(leaveRepo.save(leave));
    }

    @Override
    public List<LeaveResponseDTO> getAllLeaves() {
        return leaveRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    //  Entity → DTO mapper
    private LeaveResponseDTO mapToResponse(LeaveRequest leave) {
        LeaveResponseDTO dto = new LeaveResponseDTO();
        dto.setId(leave.getId());
        dto.setStartDate(leave.getStartDate());
        dto.setEndDate(leave.getEndDate());
        dto.setReason(leave.getReason());
        dto.setStatus(leave.getStatus());
        dto.setAppliedAt(leave.getAppliedAt());
        return dto;
    }
}
