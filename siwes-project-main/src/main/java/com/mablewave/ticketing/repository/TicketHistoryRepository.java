package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.TicketHistory;
import com.mablewave.ticketing.entity.enums.HistoryEventType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketHistoryRepository
        extends JpaRepository<TicketHistory, Long> {

    List<TicketHistory> findByTicketIdOrderByCreatedAtAsc(
            Long ticketId
    );

    List<TicketHistory> findByTicketIdAndEventTypeOrderByCreatedAtAsc(
            Long ticketId,
            HistoryEventType eventType
    );

    List<TicketHistory> findByPerformedByIdOrderByCreatedAtDesc(
            Long userId
    );

    long countByTicketId(Long ticketId);

    void deleteByTicketId(Long ticketId);
}