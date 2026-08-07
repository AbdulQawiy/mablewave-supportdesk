package com.mablewave.ticketing.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketFeedbackRequest {

    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;

    private String comment;

    private Boolean satisfied;

    @NotNull
    private Long ticketId;

    @NotNull
    private Long submittedById;
}