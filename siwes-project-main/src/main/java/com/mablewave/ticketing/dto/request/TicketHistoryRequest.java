package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.HistoryEventType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketHistoryRequest {

    @NotNull
    private HistoryEventType eventType;

    private String fieldName;

    private String oldValue;

    private String newValue;

    private String description;

    @NotNull
    private Long ticketId;

    private Long performedById;
}