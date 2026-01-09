package com.example.ELMS.repository;

import com.example.ELMS.dto.LeaveRequestDTO;
import com.example.ELMS.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByUser_UserId(Long userId);

    List<LeaveRequest> findByUser_Manager_UserId(Long managerId);
}
