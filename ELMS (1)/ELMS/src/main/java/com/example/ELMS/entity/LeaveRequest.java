package com.example.ELMS.entity;

import com.example.ELMS.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "leave_requests")

public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    private LocalDate startDate;
    private LocalDate endDate;


    private String reason;


    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;


    private LocalDateTime appliedAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
}