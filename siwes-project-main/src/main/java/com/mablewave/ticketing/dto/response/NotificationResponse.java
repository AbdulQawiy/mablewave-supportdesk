package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.NotificationType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class NotificationResponse {

    private Long id;

    private NotificationType notificationType;

    private String title;

    private String message;

    private boolean read;

    private LocalDateTime readAt;

    private Long recipientId;

    private String recipientName;

    private Long ticketId;

    private String ticketReference;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}