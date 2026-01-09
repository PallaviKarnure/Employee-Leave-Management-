package com.example.ELMS.dto;

import com.example.ELMS.enums.Status;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
public class LeaveRequestDTO {
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
}
