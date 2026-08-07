package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.Notification;
import com.mablewave.ticketing.entity.enums.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    Page<Notification> findByRecipientIdOrderByCreatedAtDesc(
            Long recipientUserId,
            Pageable pageable
    );

    List<Notification> findByRecipientIdAndReadFalseOrderByCreatedAtDesc(
            Long recipientUserId
    );

    List<Notification> findByTicketIdOrderByCreatedAtDesc(
            Long ticketId
    );

    List<Notification> findByRecipientIdAndNotificationType(
            Long recipientUserId,
            NotificationType notificationType
    );

    long countByRecipientIdAndReadFalse(
            Long recipientUserId
    );



    List<Notification> findByRecipientIdOrderByCreatedAtDesc(
            Long recipientUserId
    );

    void deleteByRecipientId(Long recipientUserId);
}
