package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.RoleRequest;
import com.mablewave.ticketing.dto.response.RoleResponse;
import com.mablewave.ticketing.entity.Role;
import com.mablewave.ticketing.mapper.RoleMapper;
import com.mablewave.ticketing.repository.PermissionRepository;
import com.mablewave.ticketing.repository.RoleRepository;
import com.mablewave.ticketing.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository repository;
    private final PermissionRepository permissionRepository;
    private final RoleMapper mapper;

    @Override
    public RoleResponse createRole(RoleRequest request) {

        if (repository.existsByNameIgnoreCase(request.getName())) {
            throw new RuntimeException("Role already exists.");
        }

        Role role = mapper.toEntity(request);

        return mapper.toResponse(repository.save(role));
    }

    @Override
    public RoleResponse getRoleById(Long id) {

        Role role = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found."));

        return mapper.toResponse(role);
    }

    @Override
    public List<RoleResponse> getAllRoles() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public RoleResponse updateRole(Long id, RoleRequest request) {

        System.out.println("Permissionnnnsssss "+request.getPermissionIds().size());

        Role role = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found."));

        Role existing = repository
                .findByNameIgnoreCase(request.getName())
                .orElse(null);

        if (existing != null && !existing.getId().equals(id)) {
            throw new RuntimeException("Role already exists.");
        }

        mapper.updateEntity(request, role);
        role.setPermissions(new HashSet<>(permissionRepository.findAllById(request.getPermissionIds())));

        return mapper.toResponse(repository.save(role));
    }

    @Override
    public void deleteRole(Long id) {

        repository.deleteById(id);
    }
}