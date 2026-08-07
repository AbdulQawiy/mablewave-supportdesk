package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.PermissionRequest;
import com.mablewave.ticketing.dto.response.PermissionResponse;

import java.util.List;

public interface PermissionService {

    PermissionResponse createPermission(PermissionRequest request);

    PermissionResponse getPermissionById(Long id);

    List<PermissionResponse> getAllPermissions();

    PermissionResponse updatePermission(Long id, PermissionRequest request);

    void deletePermission(Long id);
}