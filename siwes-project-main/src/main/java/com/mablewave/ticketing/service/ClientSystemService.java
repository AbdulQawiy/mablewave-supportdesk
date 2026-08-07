package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.ClientSystemRequest;
import com.mablewave.ticketing.dto.response.ClientSystemResponse;

import java.util.List;

public interface ClientSystemService {

    ClientSystemResponse createClientSystem(ClientSystemRequest request);

    ClientSystemResponse getClientSystemById(Long id);

    List<ClientSystemResponse> getAllClientSystems();

    ClientSystemResponse updateClientSystem(Long id,
                                            ClientSystemRequest request);

    void deleteClientSystem(Long id);
}