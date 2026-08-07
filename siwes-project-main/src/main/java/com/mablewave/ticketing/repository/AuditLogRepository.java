package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.AuditLog;
import com.mablewave.ticketing.entity.enums.AuditAction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AuditLogRepository
        extends JpaRepository<AuditLog, Long> {

    Page<AuditLog> findByActorIdOrderByCreatedAtDesc(
            Long actorUserId,
            Pageable pageable
    );

    Page<AuditLog> findByActionOrderByCreatedAtDesc(
            AuditAction action,
            Pageable pageable
    );

    List<AuditLog> findByEntityTypeAndEntityIdOrderByCreatedAtDesc(
            String entityType,
            String entityId
    );

    List<AuditLog> findByCreatedAtBetweenOrderByCreatedAtDesc(
            LocalDateTime startDate,
            LocalDateTime endDate
    );

    Page<AuditLog> findByEntityTypeIgnoreCaseOrderByCreatedAtDesc(
            String entityType,
            Pageable pageable
    );
}