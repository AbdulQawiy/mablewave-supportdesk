package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.ClientRequest;
import com.mablewave.ticketing.dto.response.ClientResponse;
import com.mablewave.ticketing.entity.Client;
import com.mablewave.ticketing.entity.enums.ClientStatus;
import com.mablewave.ticketing.mapper.ClientMapper;
import com.mablewave.ticketing.repository.ClientRepository;
import com.mablewave.ticketing.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    @Override
    public ClientResponse createClient(ClientRequest request) {

        if(repository.existsByEmailIgnoreCase(request.getEmail())){
            throw new RuntimeException("Client already exists.");
        }

        Client client = mapper.toEntity(request);

        return mapper.toResponse(repository.save(client));
    }

    @Override
    public ClientResponse getClientById(Long id) {

        Client client = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found."));

        return mapper.toResponse(client);
    }

    @Override
    public List<ClientResponse> getAllClients() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public ClientResponse updateClient(Long id,
                                       ClientRequest request) {

        Client client = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found."));

        Client existing = repository
                .findByEmailIgnoreCase(request.getEmail())
                .orElse(null);

        if (existing != null && !existing.getId().equals(id)) {
            throw new RuntimeException("Email already exists.");
        }

        mapper.updateEntity(request, client);

        return mapper.toResponse(repository.save(client));
    }

    @Override
    public void deleteClient(Long id) {

        Client client = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found."));

        client.setStatus(ClientStatus.INACTIVE);

        repository.save(client);
    }
}