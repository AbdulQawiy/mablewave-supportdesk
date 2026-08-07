package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.AssignmentType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TicketAssignmentResponse {

    private Long id;

    private AssignmentType assignmentType;

    private String reason;

    private LocalDateTime assignedAt;

    private LocalDateTime unassignedAt;

    private Long ticketId;

    private String ticketReference;

    private Long previousStaffId;

    private String previousStaffName;

    private Long assignedStaffId;

    private String assignedStaffName;

    private Long assignedById;

    private String assignedByName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}