package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.TicketAttachmentRequest;
import com.mablewave.ticketing.dto.response.TicketAttachmentResponse;
import com.mablewave.ticketing.service.TicketAttachmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-attachments")
@RequiredArgsConstructor
public class TicketAttachmentController {

    private final TicketAttachmentService ticketAttachmentService;

    @PostMapping
    public TicketAttachmentResponse uploadAttachment(
            @Valid @RequestBody TicketAttachmentRequest request) {

        return ticketAttachmentService.uploadAttachment(request);
    }

    @GetMapping("/{id}")
    public TicketAttachmentResponse getAttachment(
            @PathVariable Long id) {

        return ticketAttachmentService.getAttachment(id);
    }

    @GetMapping("/ticket/{ticketId}")
    public List<TicketAttachmentResponse> getTicketAttachments(
            @PathVariable Long ticketId) {

        return ticketAttachmentService.getTicketAttachments(ticketId);
    }

    @DeleteMapping("/{id}")
    public void deleteAttachment(@PathVariable Long id) {
        ticketAttachmentService.deleteAttachment(id);
    }
}