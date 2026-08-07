package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.PriorityRequest;
import com.mablewave.ticketing.dto.response.PriorityResponse;
import com.mablewave.ticketing.entity.Priority;
import org.springframework.stereotype.Component;

@Component
public class PriorityMapper {

    public Priority toEntity(PriorityRequest request) {

        Priority priority = new Priority();

        priority.setCode(request.getCode());
        priority.setName(request.getName());
        priority.setDescription(request.getDescription());
        priority.setRankOrder(request.getRankOrder());
        priority.setActive(request.isActive());

        return priority;
    }

    public PriorityResponse toResponse(Priority priority) {

        PriorityResponse response = new PriorityResponse();

        response.setId(priority.getId());
        response.setCode(priority.getCode());
        response.setName(priority.getName());
        response.setDescription(priority.getDescription());
        response.setRankOrder(priority.getRankOrder());
        response.setActive(priority.isActive());
        response.setCreatedAt(priority.getCreatedAt());
        response.setUpdatedAt(priority.getUpdatedAt());

        return response;
    }

    public void updateEntity(PriorityRequest request, Priority priority) {

        priority.setCode(request.getCode());
        priority.setName(request.getName());
        priority.setDescription(request.getDescription());
        priority.setRankOrder(request.getRankOrder());
        priority.setActive(request.isActive());
    }
}