package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.ClientSystemRequest;
import com.mablewave.ticketing.dto.response.ClientSystemResponse;
import com.mablewave.ticketing.entity.ClientSystem;
import org.springframework.stereotype.Component;

@Component
public class ClientSystemMapper {

    public ClientSystem toEntity(ClientSystemRequest request) {

        ClientSystem system = new ClientSystem();

        system.setSystemName(request.getSystemName());
        system.setDescription(request.getDescription());
        system.setEnvironment(request.getEnvironment());
        system.setApplicationUrl(request.getApplicationUrl());
        system.setStatus(request.getStatus());

        return system;
    }

    public ClientSystemResponse toResponse(ClientSystem system) {

        ClientSystemResponse response = new ClientSystemResponse();

        response.setId(system.getId());
        response.setSystemName(system.getSystemName());
        response.setDescription(system.getDescription());
        response.setEnvironment(system.getEnvironment());
        response.setApplicationUrl(system.getApplicationUrl());
        response.setStatus(system.getStatus());

        if (system.getClient() != null) {
            response.setClientId(system.getClient().getId());
            response.setClientName(system.getClient().getCompanyName());
        }

        response.setCreatedAt(system.getCreatedAt());
        response.setUpdatedAt(system.getUpdatedAt());

        return response;
    }

    public void updateEntity(ClientSystemRequest request,
                             ClientSystem system) {

        system.setSystemName(request.getSystemName());
        system.setDescription(request.getDescription());
        system.setEnvironment(request.getEnvironment());
        system.setApplicationUrl(request.getApplicationUrl());
        system.setStatus(request.getStatus());
    }
}