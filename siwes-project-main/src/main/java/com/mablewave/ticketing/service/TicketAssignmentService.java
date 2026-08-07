package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.TicketAssignmentRequest;
import com.mablewave.ticketing.dto.response.TicketAssignmentResponse;

import java.util.List;

public interface TicketAssignmentService {

    TicketAssignmentResponse assignTicket(
            TicketAssignmentRequest request
    );

    TicketAssignmentResponse getAssignmentById(Long id);

    List<TicketAssignmentResponse> getTicketAssignments(Long ticketId);

    List<TicketAssignmentResponse> getStaffAssignments(Long staffId);
}