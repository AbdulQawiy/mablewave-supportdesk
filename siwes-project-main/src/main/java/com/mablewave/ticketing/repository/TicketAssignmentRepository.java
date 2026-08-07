package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.TicketAssignment;
import com.mablewave.ticketing.entity.enums.AssignmentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TicketAssignmentRepository
        extends JpaRepository<TicketAssignment, Long> {

    List<TicketAssignment> findByTicketIdOrderByAssignedAtDesc(
            Long ticketId
    );

    List<TicketAssignment> findByAssignedStaffIdOrderByAssignedAtDesc(
            Long staffId
    );

    List<TicketAssignment> findByPreviousStaffId(
            Long staffId
    );

    List<TicketAssignment> findByAssignmentType(
            AssignmentType assignmentType
    );

    Optional<TicketAssignment>
    findFirstByTicketIdOrderByAssignedAtDesc(Long ticketId);

    long countByAssignedStaffId(Long staffId);
}