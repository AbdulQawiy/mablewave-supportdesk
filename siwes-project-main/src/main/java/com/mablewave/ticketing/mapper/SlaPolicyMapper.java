package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.SlaPolicyRequest;
import com.mablewave.ticketing.dto.response.SlaPolicyResponse;
import com.mablewave.ticketing.entity.SlaPolicy;
import org.springframework.stereotype.Component;

@Component
public class SlaPolicyMapper {

    public SlaPolicy toEntity(SlaPolicyRequest request) {

        SlaPolicy policy = new SlaPolicy();

        policy.setName(request.getName());
        policy.setFirstResponseMinutes(request.getFirstResponseMinutes());
        policy.setResolutionMinutes(request.getResolutionMinutes());
        policy.setWarningBeforeMinutes(request.getWarningBeforeMinutes());
        policy.setPauseWhenWaitingForCustomer(request.isPauseWhenWaitingForCustomer());
        policy.setActive(request.isActive());

        return policy;
    }

    public SlaPolicyResponse toResponse(SlaPolicy policy) {

        SlaPolicyResponse response = new SlaPolicyResponse();

        response.setId(policy.getId());
        response.setName(policy.getName());
        response.setFirstResponseMinutes(policy.getFirstResponseMinutes());
        response.setResolutionMinutes(policy.getResolutionMinutes());
        response.setWarningBeforeMinutes(policy.getWarningBeforeMinutes());
        response.setPauseWhenWaitingForCustomer(policy.isPauseWhenWaitingForCustomer());
        response.setActive(policy.isActive());

        if (policy.getPriority() != null) {
            response.setPriorityId(policy.getPriority().getId());
            response.setPriorityName(policy.getPriority().getName());
        }

        if (policy.getCategory() != null) {
            response.setCategoryId(policy.getCategory().getId());
            response.setCategoryName(policy.getCategory().getName());
        }

        response.setCreatedAt(policy.getCreatedAt());
        response.setUpdatedAt(policy.getUpdatedAt());

        return response;
    }

    public void updateEntity(SlaPolicyRequest request,
                             SlaPolicy policy) {

        policy.setName(request.getName());
        policy.setFirstResponseMinutes(request.getFirstResponseMinutes());
        policy.setResolutionMinutes(request.getResolutionMinutes());
        policy.setWarningBeforeMinutes(request.getWarningBeforeMinutes());
        policy.setPauseWhenWaitingForCustomer(request.isPauseWhenWaitingForCustomer());
        policy.setActive(request.isActive());
    }
}