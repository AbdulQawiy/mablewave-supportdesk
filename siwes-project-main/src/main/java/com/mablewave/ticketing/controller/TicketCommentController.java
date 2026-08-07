package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.TicketCommentRequest;
import com.mablewave.ticketing.dto.response.TicketCommentResponse;
import com.mablewave.ticketing.service.TicketCommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-comments")
@RequiredArgsConstructor
public class TicketCommentController {

    private final TicketCommentService ticketCommentService;

    @PostMapping
    public TicketCommentResponse addComment(
            @Valid @RequestBody TicketCommentRequest request) {

        return ticketCommentService.addComment(request);
    }

    @GetMapping("/{id}")
    public TicketCommentResponse getCommentById(
            @PathVariable Long id) {

        return ticketCommentService.getCommentById(id);
    }

    @GetMapping("/ticket/{ticketId}")
    public List<TicketCommentResponse> getCommentsByTicket(
            @PathVariable Long ticketId) {

        return ticketCommentService.getCommentsByTicket(ticketId);
    }

    @PutMapping("/{id}")
    public TicketCommentResponse updateComment(
            @PathVariable Long id,
            @Valid @RequestBody TicketCommentRequest request) {

        return ticketCommentService.updateComment(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteComment(@PathVariable Long id) {
        ticketCommentService.deleteComment(id);
    }
}