package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.AuditLogRequest;
import com.mablewave.ticketing.dto.response.AuditLogResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface AuditLogService {



    AuditLogResponse getAuditLogById(Long id);

    List<AuditLogResponse> getAuditLogsByActor(Long actorId);

    List<AuditLogResponse> getAuditLogsByAction(String action);

    List<AuditLogResponse> getAuditLogsByEntity(
            String entityType,
            String entityId
    );

    List<AuditLogResponse> getAuditLogsBetween(
            LocalDateTime startDate,
            LocalDateTime endDate
    );


}