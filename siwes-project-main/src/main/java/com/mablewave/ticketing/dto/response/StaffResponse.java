package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.StaffStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StaffResponse {

    private Long id;

    private String employeeNumber;

    private String department;

    private String jobTitle;

    private boolean available;

    private StaffStatus status;

    private Long userId;

    private String userName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}