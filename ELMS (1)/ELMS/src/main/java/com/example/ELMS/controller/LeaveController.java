package com.example.ELMS.controller;

import com.example.ELMS.dto.LeaveRequestDTO;
import com.example.ELMS.dto.LeaveResponseDTO;
import com.example.ELMS.enums.Status;
import com.example.ELMS.repository.LeaveRequestRepository;
import com.example.ELMS.repository.UserRepository;
import com.example.ELMS.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveService leaveService;
    private final LeaveRequestRepository leaveRepo;
    private final UserRepository userRepo;

    // Employee → Apply for leave
    @PostMapping("/apply/{userId}")
    public LeaveResponseDTO applyLeave(
            @PathVariable Long userId,
            @RequestBody LeaveRequestDTO requestDTO) {

        return leaveService.applyLeave(userId, requestDTO);
    }

    //  Employee → View my leave history
    @GetMapping("/my/{userId}")
    public List<LeaveResponseDTO> getMyLeaves(@PathVariable Long userId) {
        return leaveService.getMyLeaves(userId);
    }

    //  Manager → View team leave requests
    @GetMapping("/team/{managerId}")
    public List<LeaveResponseDTO> getTeamLeaves(@PathVariable Long managerId) {
        return leaveService.getTeamLeaves(managerId);
    }

    //  Manager → Approve / Reject leave
    @PutMapping("/{leaveId}/status/{status}")
    public LeaveResponseDTO approveOrRejectLeave(
            @PathVariable Long leaveId,
            @PathVariable Status status) {

        return leaveService.approveOrReject(leaveId, status);
    }

    //  Admin → View all leaves
    @GetMapping
    public List<LeaveResponseDTO> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

}
