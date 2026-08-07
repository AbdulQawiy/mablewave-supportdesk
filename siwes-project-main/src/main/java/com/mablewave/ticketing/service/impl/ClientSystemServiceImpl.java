package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.ClientSystemRequest;
import com.mablewave.ticketing.dto.response.ClientSystemResponse;
import com.mablewave.ticketing.entity.Client;
import com.mablewave.ticketing.entity.ClientSystem;
import com.mablewave.ticketing.mapper.ClientSystemMapper;
import com.mablewave.ticketing.repository.ClientRepository;
import com.mablewave.ticketing.repository.ClientSystemRepository;
import com.mablewave.ticketing.service.ClientSystemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientSystemServiceImpl implements ClientSystemService {

    private final ClientSystemRepository repository;
    private final ClientSystemMapper mapper;
    private final ClientRepository clientRepository;

    @Override
    public ClientSystemResponse createClientSystem(ClientSystemRequest request) {

        ClientSystem system = mapper.toEntity(request);

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found."));

        system.setClient(client);

        return mapper.toResponse(repository.save(system));
    }

    @Override
    public ClientSystemResponse getClientSystemById(Long id) {

        ClientSystem system = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client system not found."));

        return mapper.toResponse(system);
    }

    @Override
    public List<ClientSystemResponse> getAllClientSystems() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public ClientSystemResponse updateClientSystem(Long id,
                                                   ClientSystemRequest request) {

        ClientSystem system = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client system not found."));

        mapper.updateEntity(request, system);

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found."));

        system.setClient(client);

        return mapper.toResponse(repository.save(system));
    }


    @Override
    public void deleteClientSystem(Long id) {

        repository.deleteById(id);
    }
}