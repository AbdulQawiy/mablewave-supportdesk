package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.PermissionRequest;
import com.mablewave.ticketing.dto.response.PermissionResponse;
import com.mablewave.ticketing.entity.Permission;
import com.mablewave.ticketing.mapper.PermissionMapper;
import com.mablewave.ticketing.repository.PermissionRepository;
import com.mablewave.ticketing.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository repository;
    private final PermissionMapper mapper;

    @Override
    public PermissionResponse createPermission(PermissionRequest request) {

        if (repository.existsByNameIgnoreCase(request.getName())) {
            throw new RuntimeException("Permission already exists.");
        }

        Permission permission = mapper.toEntity(request);

        return mapper.toResponse(repository.save(permission));
    }

    @Override
    public PermissionResponse getPermissionById(Long id) {

        Permission permission = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Permission not found."));

        return mapper.toResponse(permission);
    }

    @Override
    public List<PermissionResponse> getAllPermissions() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public PermissionResponse updatePermission(Long id,
                                               PermissionRequest request) {

        Permission permission = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Permission not found."));

        mapper.updateEntity(request, permission);

        Permission existing = repository
                .findByNameIgnoreCase(request.getName())
                .orElse(null);

        if (existing != null && !existing.getId().equals(id)) {
            throw new RuntimeException("Permission already exists.");
        }

        return mapper.toResponse(repository.save(permission));
    }

    @Override
    public void deletePermission(Long id) {

        repository.deleteById(id);
    }
}