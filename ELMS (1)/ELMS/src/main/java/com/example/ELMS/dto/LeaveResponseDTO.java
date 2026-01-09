package com.example.ELMS.dto;

import com.example.ELMS.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LeaveResponseDTO {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private Status status;
    private LocalDateTime appliedAt;



}

