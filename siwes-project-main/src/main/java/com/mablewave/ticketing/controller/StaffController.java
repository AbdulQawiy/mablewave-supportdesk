package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.StaffRequest;
import com.mablewave.ticketing.dto.response.StaffResponse;
import com.mablewave.ticketing.service.StaffService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @PostMapping
    public StaffResponse createStaff(
            @Valid @RequestBody StaffRequest request) {

        return staffService.createStaff(request);
    }

    @GetMapping("/{id}")
    public StaffResponse getStaffById(
            @PathVariable Long id) {

        return staffService.getStaffById(id);
    }

    @GetMapping
    public List<StaffResponse> getAllStaff() {
        return staffService.getAllStaff();
    }

    @PutMapping("/{id}")
    public StaffResponse updateStaff(
            @PathVariable Long id,
            @Valid @RequestBody StaffRequest request) {

        return staffService.updateStaff(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteStaff(@PathVariable Long id) {
        staffService.deleteStaff(id);
    }
}