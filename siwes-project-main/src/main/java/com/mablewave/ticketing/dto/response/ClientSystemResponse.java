package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.SystemStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ClientSystemResponse {

    private Long id;

    private String systemName;

    private String description;

    private String environment;

    private String applicationUrl;

    private SystemStatus status;

    private Long clientId;

    private String clientName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}