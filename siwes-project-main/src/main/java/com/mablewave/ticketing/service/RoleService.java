package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.RoleRequest;
import com.mablewave.ticketing.dto.response.RoleResponse;

import java.util.List;

public interface RoleService {

    RoleResponse createRole(RoleRequest request);

    RoleResponse getRoleById(Long id);

    List<RoleResponse> getAllRoles();

    RoleResponse updateRole(Long id, RoleRequest request);

    void deleteRole(Long id);
}