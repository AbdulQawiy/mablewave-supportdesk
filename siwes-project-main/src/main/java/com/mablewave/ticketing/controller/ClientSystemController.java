package com.mablewave.ticketing.controller;

import com.mablewave.ticketing.dto.request.ClientSystemRequest;
import com.mablewave.ticketing.dto.response.ClientSystemResponse;
import com.mablewave.ticketing.service.ClientSystemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client-systems")
@RequiredArgsConstructor
public class ClientSystemController {

    private final ClientSystemService clientSystemService;

    @PostMapping
    public ClientSystemResponse createClientSystem(
            @Valid @RequestBody ClientSystemRequest request) {

        return clientSystemService.createClientSystem(request);
    }

    @GetMapping("/{id}")
    public ClientSystemResponse getClientSystemById(
            @PathVariable Long id) {

        return clientSystemService.getClientSystemById(id);
    }

    @GetMapping
    public List<ClientSystemResponse> getAllClientSystems() {
        return clientSystemService.getAllClientSystems();
    }

    @PutMapping("/{id}")
    public ClientSystemResponse updateClientSystem(
            @PathVariable Long id,
            @Valid @RequestBody ClientSystemRequest request) {

        return clientSystemService.updateClientSystem(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteClientSystem(@PathVariable Long id) {
        clientSystemService.deleteClientSystem(id);
    }
}