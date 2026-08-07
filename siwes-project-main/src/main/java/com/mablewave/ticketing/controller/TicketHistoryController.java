package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.response.TicketHistoryResponse;
import com.mablewave.ticketing.service.TicketHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-history")
@RequiredArgsConstructor
public class TicketHistoryController {

    private final TicketHistoryService ticketHistoryService;

    @GetMapping("/ticket/{ticketId}")
    public List<TicketHistoryResponse> getTicketHistory(
            @PathVariable Long ticketId) {

        return ticketHistoryService.getTicketHistory(ticketId);
    }
}