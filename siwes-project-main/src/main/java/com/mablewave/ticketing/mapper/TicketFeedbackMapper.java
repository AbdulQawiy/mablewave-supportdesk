package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.TicketFeedbackRequest;
import com.mablewave.ticketing.dto.response.TicketFeedbackResponse;
import com.mablewave.ticketing.entity.TicketFeedback;
import org.springframework.stereotype.Component;

@Component
public class TicketFeedbackMapper {

    public TicketFeedback toEntity(TicketFeedbackRequest request) {

        TicketFeedback feedback = new TicketFeedback();

        feedback.setRating(request.getRating());
        feedback.setComment(request.getComment());
        feedback.setSatisfied(request.getSatisfied());

        return feedback;
    }

    public TicketFeedbackResponse toResponse(TicketFeedback feedback) {

        TicketFeedbackResponse response = new TicketFeedbackResponse();

        response.setId(feedback.getId());
        response.setRating(feedback.getRating());
        response.setComment(feedback.getComment());
        response.setSatisfied(feedback.getSatisfied());

        if (feedback.getTicket() != null) {
            response.setTicketId(feedback.getTicket().getId());
            response.setTicketReference(
                    feedback.getTicket().getTicketReference()
            );
        }

        if (feedback.getSubmittedBy() != null) {
            response.setSubmittedById(
                    feedback.getSubmittedBy().getId()
            );
            response.setSubmittedByName(
                    feedback.getSubmittedBy().getFullName()
            );
        }

        response.setCreatedAt(feedback.getCreatedAt());
        response.setUpdatedAt(feedback.getUpdatedAt());

        return response;
    }
}