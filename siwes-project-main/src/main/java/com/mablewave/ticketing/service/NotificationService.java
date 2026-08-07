package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.NotificationRequest;
import com.mablewave.ticketing.dto.response.NotificationResponse;
import com.mablewave.ticketing.entity.Notification;

import java.util.List;

public interface NotificationService {

    NotificationResponse createNotification(NotificationRequest request);

    NotificationResponse getNotificationById(Long id);

    List<NotificationResponse> getNotificationsByRecipient(Long recipientId);

    List<NotificationResponse> getUnreadNotifications(Long recipientId);

    NotificationResponse markAsRead(Long id);



    long countUnreadNotifications(Long recipientId);
}