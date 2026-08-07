package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.StaffRequest;
import com.mablewave.ticketing.dto.response.StaffResponse;
import com.mablewave.ticketing.entity.Staff;
import org.springframework.stereotype.Component;

@Component
public class StaffMapper {

    public Staff toEntity(StaffRequest request) {

        Staff staff = new Staff();

        staff.setEmployeeNumber(request.getEmployeeNumber());
        staff.setDepartment(request.getDepartment());
        staff.setJobTitle(request.getJobTitle());
        staff.setAvailable(request.isAvailable());
        staff.setStatus(request.getStatus());

        return staff;
    }

    public StaffResponse toResponse(Staff staff) {

        StaffResponse response = new StaffResponse();

        response.setId(staff.getId());
        response.setEmployeeNumber(staff.getEmployeeNumber());
        response.setDepartment(staff.getDepartment());
        response.setJobTitle(staff.getJobTitle());
        response.setAvailable(staff.isAvailable());
        response.setStatus(staff.getStatus());

        if (staff.getUser() != null) {
            response.setUserId(staff.getUser().getId());
            response.setUserName(staff.getUser().getFullName());
        }

        response.setCreatedAt(staff.getCreatedAt());
        response.setUpdatedAt(staff.getUpdatedAt());

        return response;
    }

    public void updateEntity(StaffRequest request, Staff staff) {

        staff.setEmployeeNumber(request.getEmployeeNumber());
        staff.setDepartment(request.getDepartment());
        staff.setJobTitle(request.getJobTitle());
        staff.setAvailable(request.isAvailable());
        staff.setStatus(request.getStatus());
    }
}