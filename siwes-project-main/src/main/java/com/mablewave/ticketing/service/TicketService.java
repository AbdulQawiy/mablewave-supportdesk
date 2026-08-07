package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.TicketRequest;
import com.mablewave.ticketing.dto.response.TicketResponse;
import com.mablewave.ticketing.entity.enums.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TicketService {

    TicketResponse createTicket(TicketRequest request);

    TicketResponse getTicketById(Long id);

    TicketResponse getTicketByReference(String ticketReference);

    Page<TicketResponse> getAllTickets(Pageable pageable);

    Page<TicketResponse> getTicketsByStatus(
            TicketStatus status,
            Pageable pageable
    );

    Page<TicketResponse> getTicketsByClient(
            Long clientId,
            Pageable pageable
    );

    Page<TicketResponse> getTicketsByAssignedStaff(
            Long staffId,
            Pageable pageable
    );

    TicketResponse updateTicket(
            Long id,
            TicketRequest request
    );

    TicketResponse assignTicket(
            Long ticketId,
            Long staffId
    );

    TicketResponse changeStatus(
            Long ticketId,
            TicketStatus status
    );


}