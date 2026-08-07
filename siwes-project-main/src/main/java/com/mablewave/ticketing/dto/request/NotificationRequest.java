package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationRequest {

    @NotNull
    private NotificationType notificationType;

    @NotBlank
    @Size(max = 200)
    private String title;

    @NotBlank
    private String message;

    private boolean read;

    private Long recipientId;

    private Long ticketId;
}