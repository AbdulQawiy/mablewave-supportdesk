package com.mablewave.ticketing.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketRequest {


    @NotBlank
    @Size(max = 250)
    private String subject;

    @NotBlank
    private String description;

    private String rootCause;

    private String resolutionSummary;

    @NotNull
    private Long clientId;

    @NotNull
    private Long clientSystemId;

    @NotNull
    private Long categoryId;

    @NotNull
    private Long priorityId;

    private Long assignedStaffId;

    @NotNull
    private Long createdById;

}