package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.PermissionRequest;
import com.mablewave.ticketing.dto.response.PermissionResponse;
import com.mablewave.ticketing.service.PermissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;

    @PostMapping
    public PermissionResponse createPermission(
            @Valid @RequestBody PermissionRequest request) {

        return permissionService.createPermission(request);
    }

    @GetMapping("/{id}")
    public PermissionResponse getPermissionById(@PathVariable Long id) {
        return permissionService.getPermissionById(id);
    }

    @GetMapping
    public List<PermissionResponse> getAllPermissions() {
        return permissionService.getAllPermissions();
    }

    @PutMapping("/{id}")
    public PermissionResponse updatePermission(
            @PathVariable Long id,
            @Valid @RequestBody PermissionRequest request) {

        return permissionService.updatePermission(id, request);
    }

    @DeleteMapping("/{id}")
    public void deletePermission(@PathVariable Long id) {
        permissionService.deletePermission(id);
    }
}