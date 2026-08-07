package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.NotificationRequest;
import com.mablewave.ticketing.dto.response.NotificationResponse;
import com.mablewave.ticketing.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public NotificationResponse createNotification(
            @Valid @RequestBody NotificationRequest request) {

        return notificationService.createNotification(request);
    }

    @GetMapping("/{id}")
    public NotificationResponse getNotificationById(
            @PathVariable Long id) {

        return notificationService.getNotificationById(id);
    }

    @GetMapping("/recipient/{recipientId}")
    public List<NotificationResponse> getNotificationsByRecipient(
            @PathVariable Long recipientId) {

        return notificationService.getNotificationsByRecipient(recipientId);
    }

    @GetMapping("/recipient/{recipientId}/unread")
    public List<NotificationResponse> getUnreadNotifications(
            @PathVariable Long recipientId) {

        return notificationService.getUnreadNotifications(recipientId);
    }

    @PutMapping("/{id}/read")
    public NotificationResponse markAsRead(
            @PathVariable Long id) {

        return notificationService.markAsRead(id);
    }

    @GetMapping("/recipient/{recipientId}/count")
    public long countUnreadNotifications(
            @PathVariable Long recipientId) {

        return notificationService.countUnreadNotifications(recipientId);
    }


}