package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.NotificationRequest;
import com.mablewave.ticketing.dto.response.NotificationResponse;
import com.mablewave.ticketing.entity.Notification;
import com.mablewave.ticketing.entity.Ticket;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.mapper.NotificationMapper;
import com.mablewave.ticketing.repository.NotificationRepository;
import com.mablewave.ticketing.repository.TicketRepository;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final NotificationMapper mapper;

    @Override
    public NotificationResponse createNotification(NotificationRequest request) {

        User recipient = userRepository.findById(request.getRecipientId())
                .orElseThrow(() -> new RuntimeException("User not found."));

        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        Notification notification = mapper.toEntity(request);

        notification.setRecipient(recipient);
        notification.setTicket(ticket);
        notification.setRead(false);

        return mapper.toResponse(repository.save(notification));
    }

    @Override
    public NotificationResponse getNotificationById(Long id) {

        Notification notification = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found."));

        return mapper.toResponse(notification);
    }

    @Override
    public List<NotificationResponse> getNotificationsByRecipient(Long recipientId) {

        return repository.findByRecipientIdOrderByCreatedAtDesc(recipientId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<NotificationResponse> getUnreadNotifications(Long recipientId) {

        return repository.findByRecipientIdAndReadFalseOrderByCreatedAtDesc(recipientId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public NotificationResponse markAsRead(Long id) {

        Notification notification = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found."));

        notification.setRead(true);
        notification.setReadAt(LocalDateTime.now());

        return mapper.toResponse(repository.save(notification));
    }



    @Override
    public long countUnreadNotifications(Long recipientId) {

        return repository.countByRecipientIdAndReadFalse(recipientId);
    }
}