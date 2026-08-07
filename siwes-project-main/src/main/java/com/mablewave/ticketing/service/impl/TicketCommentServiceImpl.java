package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.TicketCommentRequest;
import com.mablewave.ticketing.dto.response.TicketCommentResponse;
import com.mablewave.ticketing.entity.Ticket;
import com.mablewave.ticketing.entity.TicketComment;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.mapper.TicketCommentMapper;
import com.mablewave.ticketing.repository.TicketCommentRepository;
import com.mablewave.ticketing.repository.TicketRepository;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.TicketCommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketCommentServiceImpl implements TicketCommentService {

    private final TicketCommentRepository commentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final TicketCommentMapper mapper;

    @Override
    public TicketCommentResponse addComment(TicketCommentRequest request) {

        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        User author = userRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new RuntimeException("User not found."));

        TicketComment comment = mapper.toEntity(request);

        comment.setTicket(ticket);
        comment.setAuthor(author);

        return mapper.toResponse(commentRepository.save(comment));
    }

    @Override
    public TicketCommentResponse getCommentById(Long id) {

        TicketComment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found."));

        return mapper.toResponse(comment);
    }

    @Override
    public List<TicketCommentResponse> getCommentsByTicket(Long ticketId) {

        return commentRepository.findByTicketIdOrderByCreatedAtAsc(ticketId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public TicketCommentResponse updateComment(Long id,
                                               TicketCommentRequest request) {

        TicketComment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found."));

        comment.setMessage(request.getMessage());
        comment.setVisibility(request.getVisibility());
        comment.setEdited(true);

        return mapper.toResponse(commentRepository.save(comment));
    }

    @Override
    public void deleteComment(Long id) {

        TicketComment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found."));

        commentRepository.delete(comment);
    }
}