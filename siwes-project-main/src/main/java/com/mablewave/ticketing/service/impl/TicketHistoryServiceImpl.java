package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.response.TicketHistoryResponse;
import com.mablewave.ticketing.mapper.TicketHistoryMapper;
import com.mablewave.ticketing.repository.TicketHistoryRepository;
import com.mablewave.ticketing.service.TicketHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketHistoryServiceImpl implements TicketHistoryService {

    private final TicketHistoryRepository repository;
    private final TicketHistoryMapper mapper;

    @Override
    public List<TicketHistoryResponse> getTicketHistory(Long ticketId) {

        return repository.findByTicketIdOrderByCreatedAtAsc(ticketId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<TicketHistoryResponse> getHistoryByUser(Long userId) {

        return repository.findByPerformedByIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}