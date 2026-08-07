package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.HistoryEventType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TicketHistoryResponse {

    private Long id;

    private HistoryEventType eventType;

    private String fieldName;

    private String oldValue;

    private String newValue;

    private String description;

    private Long ticketId;

    private String ticketReference;

    private Long performedById;

    private String performedByName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}