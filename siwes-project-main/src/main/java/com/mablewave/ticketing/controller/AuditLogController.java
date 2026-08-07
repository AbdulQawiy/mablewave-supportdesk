package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.AuditLogRequest;
import com.mablewave.ticketing.dto.response.AuditLogResponse;
import com.mablewave.ticketing.service.AuditLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;



    @GetMapping("/{id}")
    public AuditLogResponse getAuditLogById(@PathVariable Long id) {
        return auditLogService.getAuditLogById(id);
    }

    @GetMapping("/actor/{actorId}")
    public List<AuditLogResponse> getAuditLogsByActor(
            @PathVariable Long actorId) {

        return auditLogService.getAuditLogsByActor(actorId);
    }

    @GetMapping("/action/{action}")
    public List<AuditLogResponse> getAuditLogsByAction(
            @PathVariable String action) {

        return auditLogService.getAuditLogsByAction(action);
    }

    @GetMapping("/entity")
    public List<AuditLogResponse> getAuditLogsByEntity(
            @RequestParam String entityType,
            @RequestParam String entityId) {

        return auditLogService.getAuditLogsByEntity(entityType, entityId);
    }

    @GetMapping("/between")
    public List<AuditLogResponse> getAuditLogsBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startDate,

            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endDate) {

        return auditLogService.getAuditLogsBetween(startDate, endDate);
    }



}