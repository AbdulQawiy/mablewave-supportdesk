package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.NotificationRequest;
import com.mablewave.ticketing.dto.response.NotificationResponse;
import com.mablewave.ticketing.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public Notification toEntity(NotificationRequest request) {

        Notification notification = new Notification();

        notification.setNotificationType(request.getNotificationType());
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setRead(request.isRead());

        return notification;
    }

    public NotificationResponse toResponse(Notification notification) {

        NotificationResponse response = new NotificationResponse();

        response.setId(notification.getId());
        response.setNotificationType(notification.getNotificationType());
        response.setTitle(notification.getTitle());
        response.setMessage(notification.getMessage());
        response.setRead(notification.isRead());
        response.setReadAt(notification.getReadAt());

        if (notification.getRecipient() != null) {
            response.setRecipientId(notification.getRecipient().getId());
            response.setRecipientName(notification.getRecipient().getFullName());
        }

        if (notification.getTicket() != null) {
            response.setTicketId(notification.getTicket().getId());
            response.setTicketReference(notification.getTicket().getTicketReference());
        }

        response.setCreatedAt(notification.getCreatedAt());
        response.setUpdatedAt(notification.getUpdatedAt());

        return response;
    }

    public void updateEntity(NotificationRequest request,
                             Notification notification) {

        notification.setNotificationType(request.getNotificationType());
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setRead(request.isRead());
    }
}