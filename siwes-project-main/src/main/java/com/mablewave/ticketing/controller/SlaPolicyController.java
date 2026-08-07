package com.mablewave.ticketing.controller;


import com.mablewave.ticketing.dto.request.SlaPolicyRequest;
import com.mablewave.ticketing.dto.response.SlaPolicyResponse;
import com.mablewave.ticketing.service.SlaPolicyService;


import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/sla-policies")
@RequiredArgsConstructor
public class SlaPolicyController {


    private final SlaPolicyService slaPolicyService;




    @PostMapping
    public ResponseEntity<SlaPolicyResponse> create(
            @Valid @RequestBody SlaPolicyRequest request
    ){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                    slaPolicyService.create(request)
                );
    }





    @GetMapping
    public ResponseEntity<List<SlaPolicyResponse>> getAll(){

        return ResponseEntity.ok(
                slaPolicyService.getAll()
        );
    }





    @GetMapping("/{id}")
    public ResponseEntity<SlaPolicyResponse> getById(
            @PathVariable Long id
    ){

        return ResponseEntity.ok(
                slaPolicyService.getById(id)
        );
    }





    @GetMapping("/active")
    public ResponseEntity<List<SlaPolicyResponse>> active(){

        return ResponseEntity.ok(
                slaPolicyService.getActivePolicies()
        );
    }





    @GetMapping("/priority/{priorityId}")
    public ResponseEntity<List<SlaPolicyResponse>> byPriority(
            @PathVariable Long priorityId
    ){

        return ResponseEntity.ok(
                slaPolicyService.findByPriority(priorityId)
        );
    }





    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<SlaPolicyResponse>> byCategory(
            @PathVariable Long categoryId
    ){

        return ResponseEntity.ok(
                slaPolicyService.findByCategory(categoryId)
        );
    }





    @PutMapping("/{id}")
    public ResponseEntity<SlaPolicyResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody SlaPolicyRequest request
    ){

        return ResponseEntity.ok(
                slaPolicyService.update(id, request)
        );
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ){

        slaPolicyService.delete(id);

        return ResponseEntity.noContent().build();
    }

}