package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.AuditAction;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AuditLogResponse {

    private Long id;

    private AuditAction action;

    private String entityType;

    private String entityId;

    private String description;

    private String oldValues;

    private String newValues;

    private String ipAddress;

    private String userAgent;

    private Long actorId;

    private String actorName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}