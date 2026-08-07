package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.PriorityRequest;
import com.mablewave.ticketing.dto.response.PriorityResponse;
import com.mablewave.ticketing.service.PriorityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/priorities")
@RequiredArgsConstructor
public class PriorityController {

    private final PriorityService priorityService;

    @PostMapping
    public PriorityResponse createPriority(
            @Valid @RequestBody PriorityRequest request) {

        return priorityService.createPriority(request);
    }

    @GetMapping("/{id}")
    public PriorityResponse getPriorityById(@PathVariable Long id) {
        return priorityService.getPriorityById(id);
    }

    @GetMapping
    public List<PriorityResponse> getAllPriorities() {
        return priorityService.getAllPriorities();
    }

    @PutMapping("/{id}")
    public PriorityResponse updatePriority(
            @PathVariable Long id,
            @Valid @RequestBody PriorityRequest request) {

        return priorityService.updatePriority(id, request);
    }

    @DeleteMapping("/{id}")
    public void deletePriority(@PathVariable Long id) {
        priorityService.deletePriority(id);
    }
}