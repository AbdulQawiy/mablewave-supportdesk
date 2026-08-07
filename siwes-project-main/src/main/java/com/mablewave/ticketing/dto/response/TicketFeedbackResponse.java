package com.mablewave.ticketing.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TicketFeedbackResponse {

    private Long id;

    private Integer rating;

    private String comment;

    private Boolean satisfied;

    private Long ticketId;

    private String ticketReference;

    private Long submittedById;

    private String submittedByName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}