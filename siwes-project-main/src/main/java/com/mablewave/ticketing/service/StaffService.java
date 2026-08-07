package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.StaffRequest;
import com.mablewave.ticketing.dto.response.StaffResponse;

import java.util.List;

public interface StaffService {

    StaffResponse createStaff(StaffRequest request);

    StaffResponse getStaffById(Long id);

    List<StaffResponse> getAllStaff();

    StaffResponse updateStaff(Long id, StaffRequest request);

    void deleteStaff(Long id);
}