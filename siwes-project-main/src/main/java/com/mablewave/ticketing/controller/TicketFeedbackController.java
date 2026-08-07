package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.TicketFeedbackRequest;
import com.mablewave.ticketing.dto.response.TicketFeedbackResponse;
import com.mablewave.ticketing.service.TicketFeedbackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-feedback")
@RequiredArgsConstructor
public class TicketFeedbackController {

    private final TicketFeedbackService ticketFeedbackService;

    @PostMapping
    public TicketFeedbackResponse submitFeedback(
            @Valid @RequestBody TicketFeedbackRequest request) {

        return ticketFeedbackService.submitFeedback(request);
    }

    @GetMapping("/{id}")
    public TicketFeedbackResponse getFeedbackById(
            @PathVariable Long id) {

        return ticketFeedbackService.getFeedbackById(id);
    }

    @GetMapping("/ticket/{ticketId}")
    public TicketFeedbackResponse getFeedbackByTicket(
            @PathVariable Long ticketId) {

        return ticketFeedbackService.getFeedbackByTicket(ticketId);
    }

    @GetMapping
    public List<TicketFeedbackResponse> getAllFeedback() {
        return ticketFeedbackService.getAllFeedback();
    }

    @GetMapping("/average-rating")
    public Double getAverageRating() {
        return ticketFeedbackService.getAverageRating();
    }

}