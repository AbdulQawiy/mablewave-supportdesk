package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.RoleRequest;
import com.mablewave.ticketing.dto.response.RoleResponse;
import com.mablewave.ticketing.entity.Permission;
import com.mablewave.ticketing.entity.Role;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class RoleMapper {

    public Role toEntity(RoleRequest request) {

        Role role = new Role();

        role.setName(request.getName());
        role.setDescription(request.getDescription());
        role.setActive(request.isActive());

        return role;
    }

    public RoleResponse toResponse(Role role) {

        RoleResponse response = new RoleResponse();

        response.setId(role.getId());
        response.setName(role.getName());
        response.setDescription(role.getDescription());
        response.setActive(role.isActive());
        response.setCreatedAt(role.getCreatedAt());
        response.setUpdatedAt(role.getUpdatedAt());

        if (role.getPermissions() != null) {
            response.setPermissions(
                    role.getPermissions()
                            .stream()
                            .map(Permission::getName)
                            .collect(Collectors.toSet())
            );
        }

        response.setCreatedAt(role.getCreatedAt());
        response.setUpdatedAt(role.getUpdatedAt());

        return response;
    }

    public void updateEntity(RoleRequest request, Role role) {

        role.setName(request.getName());
        role.setDescription(request.getDescription());
        role.setActive(request.isActive());
    }
}