package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.AuditLogRequest;
import com.mablewave.ticketing.dto.response.AuditLogResponse;
import com.mablewave.ticketing.entity.AuditLog;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.entity.enums.AuditAction;
import com.mablewave.ticketing.mapper.AuditLogMapper;
import com.mablewave.ticketing.repository.AuditLogRepository;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository repository;
    private final UserRepository userRepository;
    private final AuditLogMapper mapper;



    @Override
    public AuditLogResponse getAuditLogById(Long id) {

        AuditLog auditLog = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Audit log not found."));

        return mapper.toResponse(auditLog);
    }

    @Override
    public List<AuditLogResponse> getAuditLogsByActor(Long actorId) {

        return repository
                .findByActorIdOrderByCreatedAtDesc(
                        actorId,
                        PageRequest.of(0, 100)
                )
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<AuditLogResponse> getAuditLogsByAction(String action) {

        return repository
                .findByActionOrderByCreatedAtDesc(
                        AuditAction.valueOf(action.toUpperCase()),
                        PageRequest.of(0, 100)
                )
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<AuditLogResponse> getAuditLogsByEntity(
            String entityType,
            String entityId) {

        return repository
                .findByEntityTypeAndEntityIdOrderByCreatedAtDesc(
                        entityType,
                        entityId
                )
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<AuditLogResponse> getAuditLogsBetween(
            java.time.LocalDateTime startDate,
            java.time.LocalDateTime endDate) {

        return repository
                .findByCreatedAtBetweenOrderByCreatedAtDesc(
                        startDate,
                        endDate
                )
                .stream()
                .map(mapper::toResponse)
                .toList();
    }


}