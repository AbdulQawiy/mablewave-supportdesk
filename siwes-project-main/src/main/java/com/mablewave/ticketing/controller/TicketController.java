package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.TicketRequest;
import com.mablewave.ticketing.dto.response.TicketResponse;
import com.mablewave.ticketing.entity.enums.TicketStatus;
import com.mablewave.ticketing.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    public TicketResponse createTicket(
            @Valid @RequestBody TicketRequest request) {

        return ticketService.createTicket(request);
    }

    @GetMapping("/{id}")
    public TicketResponse getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }

    @GetMapping("/reference/{reference}")
    public TicketResponse getTicketByReference(
            @PathVariable String reference) {

        return ticketService.getTicketByReference(reference);
    }

    @GetMapping
    public Page<TicketResponse> getAllTickets(Pageable pageable) {
        return ticketService.getAllTickets(pageable);
    }

    @GetMapping("/status/{status}")
    public Page<TicketResponse> getTicketsByStatus(
            @PathVariable TicketStatus status,
            Pageable pageable) {

        return ticketService.getTicketsByStatus(status, pageable);
    }

    @GetMapping("/client/{clientId}")
    public Page<TicketResponse> getTicketsByClient(
            @PathVariable Long clientId,
            Pageable pageable) {

        return ticketService.getTicketsByClient(clientId, pageable);
    }

    @GetMapping("/staff/{staffId}")
    public Page<TicketResponse> getTicketsByAssignedStaff(
            @PathVariable Long staffId,
            Pageable pageable) {

        return ticketService.getTicketsByAssignedStaff(staffId, pageable);
    }

    @PutMapping("/{id}")
    public TicketResponse updateTicket(
            @PathVariable Long id,
            @Valid @RequestBody TicketRequest request) {

        return ticketService.updateTicket(id, request);
    }

    @PutMapping("/{ticketId}/assign/{staffId}")
    public TicketResponse assignTicket(
            @PathVariable Long ticketId,
            @PathVariable Long staffId) {

        return ticketService.assignTicket(ticketId, staffId);
    }

    @PutMapping("/{ticketId}/status/{status}")
    public TicketResponse changeStatus(
            @PathVariable Long ticketId,
            @PathVariable TicketStatus status) {

        return ticketService.changeStatus(ticketId, status);
    }


}