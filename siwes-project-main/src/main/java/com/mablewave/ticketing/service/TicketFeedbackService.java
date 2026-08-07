package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.TicketFeedbackRequest;
import com.mablewave.ticketing.dto.response.TicketFeedbackResponse;

import java.util.List;

public interface TicketFeedbackService {

    TicketFeedbackResponse submitFeedback(
            TicketFeedbackRequest request
    );

    TicketFeedbackResponse getFeedbackById(Long id);

    TicketFeedbackResponse getFeedbackByTicket(Long ticketId);

    List<TicketFeedbackResponse> getAllFeedback();

    Double getAverageRating();


}