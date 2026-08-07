package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.response.TicketHistoryResponse;

import java.util.List;

public interface TicketHistoryService {

    List<TicketHistoryResponse> getTicketHistory(Long ticketId);

    List<TicketHistoryResponse> getHistoryByUser(Long userId);

}