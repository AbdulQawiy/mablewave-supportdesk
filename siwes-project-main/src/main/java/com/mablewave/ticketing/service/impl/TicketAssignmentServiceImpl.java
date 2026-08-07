package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.TicketAssignmentRequest;
import com.mablewave.ticketing.dto.response.TicketAssignmentResponse;
import com.mablewave.ticketing.entity.Staff;
import com.mablewave.ticketing.entity.Ticket;
import com.mablewave.ticketing.entity.TicketAssignment;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.entity.enums.TicketStatus;
import com.mablewave.ticketing.mapper.TicketAssignmentMapper;
import com.mablewave.ticketing.repository.StaffRepository;
import com.mablewave.ticketing.repository.TicketAssignmentRepository;
import com.mablewave.ticketing.repository.TicketRepository;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.TicketAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketAssignmentServiceImpl implements TicketAssignmentService {

    private final TicketAssignmentRepository repository;
    private final TicketRepository ticketRepository;
    private final StaffRepository staffRepository;
    private final TicketAssignmentMapper mapper;
    private final UserRepository userRepository;

    @Override
    public TicketAssignmentResponse assignTicket(
            TicketAssignmentRequest request) {

        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        Staff assignedStaff = staffRepository.findById(request.getAssignedStaffId())
                .orElseThrow(() -> new RuntimeException("Staff not found."));

        User assignedBy = userRepository.findById(request.getAssignedById())
                .orElseThrow(() -> new RuntimeException("User not found."));

        TicketAssignment assignment = mapper.toEntity(request);

        assignment.setTicket(ticket);
        assignment.setAssignedStaff(assignedStaff);
        assignment.setAssignedBy(assignedBy);
        assignment.setPreviousStaff(ticket.getAssignedStaff());
        TicketAssignment saved = repository.save(assignment);

        ticket.setAssignedStaff(assignedStaff);
        ticket.setStatus(TicketStatus.IN_PROGRESS);
        ticketRepository.save(ticket);

        return mapper.toResponse(saved);
    }

    @Override
    public TicketAssignmentResponse getAssignmentById(Long id) {

        TicketAssignment assignment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found."));

        return mapper.toResponse(assignment);
    }

    @Override
    public List<TicketAssignmentResponse> getTicketAssignments(Long ticketId) {

        return repository.findByTicketIdOrderByAssignedAtDesc(ticketId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<TicketAssignmentResponse> getStaffAssignments(Long staffId) {

        return repository.findByAssignedStaffIdOrderByAssignedAtDesc(staffId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}