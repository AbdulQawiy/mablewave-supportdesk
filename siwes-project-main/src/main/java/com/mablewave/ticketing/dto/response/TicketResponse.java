package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.TicketStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TicketResponse {

    private Long id;

    private String ticketReference;

    private String subject;

    private String description;

    private TicketStatus status;

    private String rootCause;

    private String resolutionSummary;

    private LocalDateTime assignedAt;

    private LocalDateTime firstResponseAt;

    private LocalDateTime dueAt;

    private LocalDateTime resolvedAt;

    private LocalDateTime closedAt;

    private boolean slaBreached;

    private Integer reopenCount;

    private Long clientId;
    private String clientName;

    private Long clientSystemId;
    private String clientSystemName;

    private Long categoryId;
    private String categoryName;

    private Long priorityId;
    private String priorityName;

    private Long assignedStaffId;
    private String assignedStaffName;

    private Long createdById;
    private String createdByName;

    private Long slaPolicyId;
    private String slaPolicyName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}