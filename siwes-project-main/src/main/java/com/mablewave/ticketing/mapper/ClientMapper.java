package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.ClientRequest;
import com.mablewave.ticketing.dto.response.ClientResponse;
import com.mablewave.ticketing.entity.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequest request) {

        Client client = new Client();

        client.setCompanyName(request.getCompanyName());
        client.setContactPerson(request.getContactPerson());
        client.setEmail(request.getEmail());
        client.setPhoneNumber(request.getPhoneNumber());
        client.setAddress(request.getAddress());
        client.setStatus(request.getStatus());

        return client;
    }

    public ClientResponse toResponse(Client client) {

        ClientResponse response = new ClientResponse();

        response.setId(client.getId());
        response.setCompanyName(client.getCompanyName());
        response.setContactPerson(client.getContactPerson());
        response.setEmail(client.getEmail());
        response.setPhoneNumber(client.getPhoneNumber());
        response.setAddress(client.getAddress());
        response.setStatus(client.getStatus());
        response.setCreatedAt(client.getCreatedAt());
        response.setUpdatedAt(client.getUpdatedAt());

        return response;
    }

    public void updateEntity(ClientRequest request, Client client) {

        client.setCompanyName(request.getCompanyName());
        client.setContactPerson(request.getContactPerson());
        client.setEmail(request.getEmail());
        client.setPhoneNumber(request.getPhoneNumber());
        client.setAddress(request.getAddress());
        client.setStatus(request.getStatus());
    }
}