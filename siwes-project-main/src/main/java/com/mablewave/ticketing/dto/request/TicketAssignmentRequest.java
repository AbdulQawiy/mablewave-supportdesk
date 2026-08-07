package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.AssignmentType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketAssignmentRequest {

    @NotNull
    private AssignmentType assignmentType;

    @Size(max = 1000)
    private String reason;

    @NotNull
    private Long ticketId;

    private Long previousStaffId;

    private Long assignedStaffId;

    @NotNull
    private Long assignedById;
}