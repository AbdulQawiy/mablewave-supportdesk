package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.AuditAction;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuditLogRequest {

    @NotNull
    private AuditAction action;

    @NotBlank
    @Size(max = 100)
    private String entityType;

    private String entityId;

    @Size(max = 1000)
    private String description;

    private String oldValues;

    private String newValues;

    @Size(max = 60)
    private String ipAddress;

    @Size(max = 1000)
    private String userAgent;

    private Long actorId;
}