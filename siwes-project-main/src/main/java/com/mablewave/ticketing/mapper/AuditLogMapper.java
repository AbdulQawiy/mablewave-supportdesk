package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.AuditLogRequest;
import com.mablewave.ticketing.dto.response.AuditLogResponse;
import com.mablewave.ticketing.entity.AuditLog;
import org.springframework.stereotype.Component;

@Component
public class AuditLogMapper {

    public AuditLog toEntity(AuditLogRequest request) {

        AuditLog log = new AuditLog();

        log.setAction(request.getAction());
        log.setEntityType(request.getEntityType());
        log.setEntityId(request.getEntityId());
        log.setDescription(request.getDescription());
        log.setOldValues(request.getOldValues());
        log.setNewValues(request.getNewValues());
        log.setIpAddress(request.getIpAddress());
        log.setUserAgent(request.getUserAgent());

        return log;
    }

    public AuditLogResponse toResponse(AuditLog log) {

        AuditLogResponse response = new AuditLogResponse();

        response.setId(log.getId());
        response.setAction(log.getAction());
        response.setEntityType(log.getEntityType());
        response.setEntityId(log.getEntityId());
        response.setDescription(log.getDescription());
        response.setOldValues(log.getOldValues());
        response.setNewValues(log.getNewValues());
        response.setIpAddress(log.getIpAddress());
        response.setUserAgent(log.getUserAgent());

        if (log.getActor() != null) {
            response.setActorId(log.getActor().getId());
            response.setActorName(log.getActor().getFullName());
        }

        response.setCreatedAt(log.getCreatedAt());
        response.setUpdatedAt(log.getUpdatedAt());

        return response;
    }

    public void updateEntity(AuditLogRequest request,
                             AuditLog log) {

        log.setAction(request.getAction());
        log.setEntityType(request.getEntityType());
        log.setEntityId(request.getEntityId());
        log.setDescription(request.getDescription());
        log.setOldValues(request.getOldValues());
        log.setNewValues(request.getNewValues());
        log.setIpAddress(request.getIpAddress());
        log.setUserAgent(request.getUserAgent());
    }
}