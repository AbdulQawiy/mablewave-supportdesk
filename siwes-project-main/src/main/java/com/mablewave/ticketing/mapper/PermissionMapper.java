package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.PermissionRequest;
import com.mablewave.ticketing.dto.response.PermissionResponse;
import com.mablewave.ticketing.entity.Permission;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {

    public Permission toEntity(PermissionRequest request) {

        Permission permission = new Permission();

        permission.setName(request.getName());
        permission.setDescription(request.getDescription());

        return permission;
    }

    public PermissionResponse toResponse(Permission permission) {

        PermissionResponse response = new PermissionResponse();

        response.setId(permission.getId());
        response.setName(permission.getName());
        response.setDescription(permission.getDescription());
        response.setCreatedAt(permission.getCreatedAt());
        response.setUpdatedAt(permission.getUpdatedAt());

        return response;
    }

    public void updateEntity(PermissionRequest request,
                             Permission permission) {

        permission.setName(request.getName());
        permission.setDescription(request.getDescription());
    }
}