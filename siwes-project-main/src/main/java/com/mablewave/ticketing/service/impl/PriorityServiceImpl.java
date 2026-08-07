package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.PriorityRequest;
import com.mablewave.ticketing.dto.response.PriorityResponse;
import com.mablewave.ticketing.entity.Priority;
import com.mablewave.ticketing.mapper.PriorityMapper;
import com.mablewave.ticketing.repository.PriorityRepository;
import com.mablewave.ticketing.service.PriorityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PriorityServiceImpl implements PriorityService {

    private final PriorityRepository repository;
    private final PriorityMapper mapper;

    @Override
    public PriorityResponse createPriority(PriorityRequest request) {

        if(repository.existsByCodeIgnoreCase(request.getCode())){
            throw new RuntimeException("Priority already exists.");
        }

        Priority priority = mapper.toEntity(request);

        return mapper.toResponse(repository.save(priority));
    }

    @Override
    public PriorityResponse getPriorityById(Long id) {

        Priority priority = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Priority not found."));

        return mapper.toResponse(priority);
    }

    @Override
    public List<PriorityResponse> getAllPriorities() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public PriorityResponse updatePriority(Long id,
                                           PriorityRequest request) {

        Priority priority = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Priority not found."));

        Priority existing = repository
                .findByCodeIgnoreCase(request.getCode())
                .orElse(null);

        if (existing != null && !existing.getId().equals(id)) {
            throw new RuntimeException("Priority already exists.");
        }

        mapper.updateEntity(request, priority);

        return mapper.toResponse(repository.save(priority));
    }

    @Override
    public void deletePriority(Long id) {

        repository.deleteById(id);
    }
}