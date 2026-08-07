package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.TicketAttachmentRequest;
import com.mablewave.ticketing.dto.response.TicketAttachmentResponse;
import com.mablewave.ticketing.entity.Ticket;
import com.mablewave.ticketing.entity.TicketAttachment;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.mapper.TicketAttachmentMapper;
import com.mablewave.ticketing.repository.TicketAttachmentRepository;
import com.mablewave.ticketing.repository.TicketRepository;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.TicketAttachmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketAttachmentServiceImpl implements TicketAttachmentService {

    private final TicketAttachmentRepository repository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final TicketAttachmentMapper mapper;

    @Override
    public TicketAttachmentResponse uploadAttachment(TicketAttachmentRequest request) {

        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        User uploadedBy = userRepository.findById(request.getUploadedById())
                .orElseThrow(() -> new RuntimeException("User not found."));

        TicketAttachment attachment = mapper.toEntity(request);

        attachment.setTicket(ticket);
        attachment.setUploadedBy(uploadedBy);

        return mapper.toResponse(repository.save(attachment));
    }

    @Override
    public TicketAttachmentResponse getAttachment(Long id) {

        TicketAttachment attachment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attachment not found."));

        return mapper.toResponse(attachment);
    }

    @Override
    public List<TicketAttachmentResponse> getTicketAttachments(Long ticketId) {

        return repository.findByTicketIdOrderByCreatedAtDesc(ticketId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public void deleteAttachment(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Attachment not found.");
        }

        TicketAttachment attachment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attachment not found."));

        repository.delete(attachment);
    }
}