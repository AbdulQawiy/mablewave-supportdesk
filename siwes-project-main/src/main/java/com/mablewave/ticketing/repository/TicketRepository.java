package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.Ticket;
import com.mablewave.ticketing.entity.enums.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByTicketReferenceIgnoreCase(
            String ticketReference
    );

    boolean existsByTicketReferenceIgnoreCase(
            String ticketReference
    );

    Page<Ticket> findByStatus(
            TicketStatus status,
            Pageable pageable
    );

    Page<Ticket> findByClientId(
            Long clientId,
            Pageable pageable
    );

    Page<Ticket> findByAssignedStaffId(
            Long staffId,
            Pageable pageable
    );

    Page<Ticket> findByClientSystemId(
            Long clientSystemId,
            Pageable pageable
    );

    Page<Ticket> findByCategoryId(
            Long categoryId,
            Pageable pageable
    );

    Page<Ticket> findByPriorityId(
            Long priorityId,
            Pageable pageable
    );

    Page<Ticket> findByCreatedById(
            Long userId,
            Pageable pageable
    );

    Page<Ticket> findBySubjectContainingIgnoreCase(
            String subject,
            Pageable pageable
    );

    Page<Ticket> findByStatusAndPriorityId(
            TicketStatus status,
            Long priorityId,
            Pageable pageable
    );

    Page<Ticket> findByClientIdAndStatus(
            Long clientId,
            TicketStatus status,
            Pageable pageable
    );

    Page<Ticket> findByAssignedStaffIdAndStatus(
            Long staffId,
            TicketStatus status,
            Pageable pageable
    );

    List<Ticket> findBySlaBreachedTrue();

    List<Ticket> findByDueAtBeforeAndStatusNotIn(
            LocalDateTime dueAt,
            List<TicketStatus> statuses
    );

    List<Ticket> findByAssignedStaffIsNullAndStatus(
            TicketStatus status
    );

    long countByStatus(TicketStatus status);

    long countByAssignedStaffIdAndStatus(
            Long staffId,
            TicketStatus status
    );

    long countByClientId(Long clientId);

    long countByPriorityId(Long priorityId);
}
