package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.SlaPolicyRequest;
import com.mablewave.ticketing.dto.response.SlaPolicyResponse;

import java.util.List;

public interface SlaPolicyService {


    SlaPolicyResponse create(SlaPolicyRequest request);


    SlaPolicyResponse getById(Long id);


    List<SlaPolicyResponse> getAll();


    List<SlaPolicyResponse> getActivePolicies();


    SlaPolicyResponse update(Long id, SlaPolicyRequest request);


    void delete(Long id);


    List<SlaPolicyResponse> findByPriority(Long priorityId);


    List<SlaPolicyResponse> findByCategory(Long categoryId);

}