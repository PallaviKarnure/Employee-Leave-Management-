package com.example.ELMS.service;

import com.example.ELMS.dto.LeaveRequestDTO;
import com.example.ELMS.dto.LeaveResponseDTO;
import com.example.ELMS.enums.Status;

import java.util.List;

public interface LeaveService {


        LeaveResponseDTO applyLeave(Long userId, LeaveRequestDTO request);

        List<LeaveResponseDTO> getMyLeaves(Long userId);

        List<LeaveResponseDTO> getTeamLeaves(Long managerId);

        LeaveResponseDTO approveOrReject(Long leaveId, Status status);

        List<LeaveResponseDTO> getAllLeaves();
    }


