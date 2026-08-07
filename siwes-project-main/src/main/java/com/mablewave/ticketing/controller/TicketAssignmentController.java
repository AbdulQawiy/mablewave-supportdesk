package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.TicketAssignmentRequest;
import com.mablewave.ticketing.dto.response.TicketAssignmentResponse;
import com.mablewave.ticketing.service.TicketAssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-assignments")
@RequiredArgsConstructor
public class TicketAssignmentController {

    private final TicketAssignmentService ticketAssignmentService;

    @PostMapping
    public TicketAssignmentResponse assignTicket(
            @Valid @RequestBody TicketAssignmentRequest request) {

        return ticketAssignmentService.assignTicket(request);
    }

    @GetMapping("/{id}")
    public TicketAssignmentResponse getAssignmentById(
            @PathVariable Long id) {

        return ticketAssignmentService.getAssignmentById(id);
    }

    @GetMapping("/ticket/{ticketId}")
    public List<TicketAssignmentResponse> getTicketAssignments(
            @PathVariable Long ticketId) {

        return ticketAssignmentService.getTicketAssignments(ticketId);
    }

    @GetMapping("/staff/{staffId}")
    public List<TicketAssignmentResponse> getStaffAssignments(
            @PathVariable Long staffId) {

        return ticketAssignmentService.getStaffAssignments(staffId);
    }
}