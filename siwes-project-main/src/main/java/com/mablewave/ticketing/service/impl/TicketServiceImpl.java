package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.TicketRequest;
import com.mablewave.ticketing.dto.response.TicketResponse;
import com.mablewave.ticketing.entity.*;
import com.mablewave.ticketing.entity.enums.ClientStatus;
import com.mablewave.ticketing.entity.enums.StaffStatus;
import com.mablewave.ticketing.entity.enums.TicketStatus;
import com.mablewave.ticketing.mapper.TicketMapper;
import com.mablewave.ticketing.repository.*;
import com.mablewave.ticketing.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final ClientRepository clientRepository;
    private final ClientSystemRepository clientSystemRepository;
    private final CategoryRepository categoryRepository;
    private final PriorityRepository priorityRepository;
    private final StaffRepository staffRepository;
    private final UserRepository userRepository;
    private final SlaPolicyRepository slaPolicyRepository;

    private final TicketMapper ticketMapper;

    private String generateTicketReference() {

        return "TKT-" + System.currentTimeMillis();
    }

    @Override
    public TicketResponse createTicket(TicketRequest request) {

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found."));

        if (client.getStatus() != ClientStatus.ACTIVE) {
            throw new RuntimeException("Client is not active.");
        }

        ClientSystem clientSystem = clientSystemRepository
                .findById(request.getClientSystemId())
                .orElseThrow(() -> new RuntimeException("Client system not found."));

        if (!clientSystem.getClient().getId().equals(client.getId())) {
            throw new RuntimeException("This system does not belong to the client.");
        }

        Category category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found."));

        Priority priority = priorityRepository
                .findById(request.getPriorityId())
                .orElseThrow(() -> new RuntimeException("Priority not found."));

        User createdBy = userRepository
                .findById(request.getCreatedById())
                .orElseThrow(() -> new RuntimeException("User not found."));

        SlaPolicy slaPolicy = slaPolicyRepository
                .findFirstByPriorityIdAndCategoryIdAndActiveTrue(
                        priority.getId(),
                        category.getId()
                )
                .orElse(null);

        Ticket ticket = ticketMapper.toEntity(request);

        ticket.setTicketReference(generateTicketReference());
        ticket.setStatus(TicketStatus.OPEN);

        ticket.setClient(client);
        ticket.setClientSystem(clientSystem);
        ticket.setCategory(category);
        ticket.setPriority(priority);
        ticket.setCreatedBy(createdBy);
        ticket.setSlaPolicy(slaPolicy);

        Ticket savedTicket = ticketRepository.save(ticket);

        return ticketMapper.toResponse(savedTicket);
    }

    @Override
    public TicketResponse getTicketById(Long id) {

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        return ticketMapper.toResponse(ticket);
    }

    @Override
    public TicketResponse getTicketByReference(String ticketReference) {

        Ticket ticket = ticketRepository
                .findByTicketReferenceIgnoreCase(ticketReference)
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        return ticketMapper.toResponse(ticket);
    }

    @Override
    public Page<TicketResponse> getAllTickets(Pageable pageable) {

        return ticketRepository.findAll(pageable)
                .map(ticketMapper::toResponse);
    }

    @Override
    public Page<TicketResponse> getTicketsByStatus(
            TicketStatus status,
            Pageable pageable) {

        return ticketRepository.findByStatus(status, pageable)
                .map(ticketMapper::toResponse);
    }

    @Override
    public Page<TicketResponse> getTicketsByClient(
            Long clientId,
            Pageable pageable) {

        return ticketRepository.findByClientId(clientId, pageable)
                .map(ticketMapper::toResponse);
    }

    @Override
    public Page<TicketResponse> getTicketsByAssignedStaff(
            Long staffId,
            Pageable pageable) {

        return ticketRepository.findByAssignedStaffId(staffId, pageable)
                .map(ticketMapper::toResponse);
    }



    @Override
    public TicketResponse updateTicket(Long id,
                                       TicketRequest request) {



        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found."));

        if (client.getStatus() != ClientStatus.ACTIVE) {
            throw new RuntimeException("Client is not active.");
        }



        ClientSystem clientSystem = clientSystemRepository
                .findById(request.getClientSystemId())
                .orElseThrow(() -> new RuntimeException("Client system not found."));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found."));

        Priority priority = priorityRepository.findById(request.getPriorityId())
                .orElseThrow(() -> new RuntimeException("Priority not found."));

        ticketMapper.updateEntity(request, ticket);

        ticket.setClient(client);
        ticket.setClientSystem(clientSystem);
        ticket.setCategory(category);
        ticket.setPriority(priority);

        SlaPolicy slaPolicy = slaPolicyRepository
                .findFirstByPriorityIdAndCategoryIdAndActiveTrue(
                        priority.getId(),
                        category.getId()
                )
                .orElse(null);

        ticket.setSlaPolicy(slaPolicy);

        if (slaPolicy != null) {
            ticket.setDueAt(
                    LocalDateTime.now()
                            .plusMinutes(slaPolicy.getResolutionMinutes())
            );
        }

        return ticketMapper.toResponse(ticketRepository.save(ticket));
    }

    @Override
    public TicketResponse assignTicket(Long ticketId,
                                       Long staffId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new RuntimeException("Staff not found."));

        if (!staff.isAvailable()) {
            throw new RuntimeException("Staff is not available.");
        }

        if (staff.getStatus() != StaffStatus.ACTIVE) {
            throw new RuntimeException("Staff is not active.");
        }

        ticket.setAssignedStaff(staff);
        ticket.setAssignedAt(java.time.LocalDateTime.now());

        return ticketMapper.toResponse(ticketRepository.save(ticket));
    }

    @Override
    public TicketResponse changeStatus(Long ticketId,
                                       TicketStatus status) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found."));

        ticket.setStatus(status);

        switch (status) {

            case RESOLVED -> ticket.setResolvedAt(java.time.LocalDateTime.now());

            case CLOSED -> ticket.setClosedAt(java.time.LocalDateTime.now());

            case IN_PROGRESS -> {
                if (ticket.getFirstResponseAt() == null) {
                    ticket.setFirstResponseAt(java.time.LocalDateTime.now());
                }
            }

            default -> {
            }
        }

        return ticketMapper.toResponse(ticketRepository.save(ticket));
    }

    }