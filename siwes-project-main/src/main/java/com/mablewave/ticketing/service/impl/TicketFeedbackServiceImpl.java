package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.TicketFeedbackRequest;
import com.mablewave.ticketing.dto.response.TicketFeedbackResponse;
import com.mablewave.ticketing.entity.Ticket;
import com.mablewave.ticketing.entity.TicketFeedback;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.mapper.TicketFeedbackMapper;
import com.mablewave.ticketing.repository.TicketFeedbackRepository;
import com.mablewave.ticketing.repository.TicketRepository;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.TicketFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketFeedbackServiceImpl implements TicketFeedbackService {

    private final TicketFeedbackRepository repository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final TicketFeedbackMapper mapper;

    @Override
    public TicketFeedbackResponse submitFeedback(
            TicketFeedbackRequest request) {

        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        User submittedBy = userRepository.findById(request.getSubmittedById())
                .orElseThrow(() -> new RuntimeException("User not found."));

        if (repository.existsByTicketId(request.getTicketId())) {
            throw new RuntimeException("Feedback already exists.");
        }

        TicketFeedback feedback = mapper.toEntity(request);

        feedback.setTicket(ticket);
        feedback.setSubmittedBy(submittedBy);

        return mapper.toResponse(repository.save(feedback));
    }

    @Override
    public TicketFeedbackResponse getFeedbackById(Long id) {

        TicketFeedback feedback = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found."));

        return mapper.toResponse(feedback);
    }

    @Override
    public TicketFeedbackResponse getFeedbackByTicket(Long ticketId) {

        TicketFeedback feedback = repository.findByTicketId(ticketId)
                .orElseThrow(() -> new RuntimeException("Feedback not found."));

        return mapper.toResponse(feedback);
    }

    @Override
    public List<TicketFeedbackResponse> getAllFeedback() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public Double getAverageRating() {

        return repository.findAverageRating();
    }


}