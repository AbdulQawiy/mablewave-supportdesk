package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.PriorityRequest;
import com.mablewave.ticketing.dto.response.PriorityResponse;

import java.util.List;

public interface PriorityService {

    PriorityResponse createPriority(PriorityRequest request);

    PriorityResponse getPriorityById(Long id);

    List<PriorityResponse> getAllPriorities();

    PriorityResponse updatePriority(Long id, PriorityRequest request);

    void deletePriority(Long id);
}