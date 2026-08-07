package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.TicketCommentRequest;
import com.mablewave.ticketing.dto.response.TicketCommentResponse;

import java.util.List;

public interface TicketCommentService {

    TicketCommentResponse addComment(TicketCommentRequest request);

    TicketCommentResponse getCommentById(Long id);

    List<TicketCommentResponse> getCommentsByTicket(Long ticketId);

    TicketCommentResponse updateComment(Long id, TicketCommentRequest request);

    void deleteComment(Long id);
}