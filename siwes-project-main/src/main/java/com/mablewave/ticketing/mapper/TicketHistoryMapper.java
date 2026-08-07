package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.TicketHistoryRequest;
import com.mablewave.ticketing.dto.response.TicketHistoryResponse;
import com.mablewave.ticketing.entity.TicketHistory;
import org.springframework.stereotype.Component;

@Component
public class TicketHistoryMapper {

    public TicketHistory toEntity(TicketHistoryRequest request){

        TicketHistory history = new TicketHistory();

        history.setEventType(request.getEventType());
        history.setFieldName(request.getFieldName());
        history.setOldValue(request.getOldValue());
        history.setNewValue(request.getNewValue());
        history.setDescription(request.getDescription());

        return history;
    }

    public TicketHistoryResponse toResponse(TicketHistory history){

        TicketHistoryResponse response = new TicketHistoryResponse();

        response.setId(history.getId());
        response.setEventType(history.getEventType());
        response.setFieldName(history.getFieldName());
        response.setOldValue(history.getOldValue());
        response.setNewValue(history.getNewValue());
        response.setDescription(history.getDescription());

        if (history.getTicket() != null) {
            response.setTicketId(history.getTicket().getId());
            response.setTicketReference(
                    history.getTicket().getTicketReference()
            );
        }

        if (history.getPerformedBy() != null) {
            response.setPerformedById(
                    history.getPerformedBy().getId()
            );
            response.setPerformedByName(
                    history.getPerformedBy().getFullName()
            );
        }

        response.setCreatedAt(history.getCreatedAt());
        response.setUpdatedAt(history.getUpdatedAt());

        return response;
    }
}