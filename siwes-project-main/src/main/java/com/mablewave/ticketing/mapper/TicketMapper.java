package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.TicketRequest;
import com.mablewave.ticketing.dto.response.TicketResponse;
import com.mablewave.ticketing.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    public Ticket toEntity(TicketRequest request) {

        Ticket ticket = new Ticket();

        ticket.setSubject(request.getSubject());
        ticket.setDescription(request.getDescription());
        ticket.setRootCause(request.getRootCause());
        ticket.setResolutionSummary(request.getResolutionSummary());

        return ticket;
    }

    public TicketResponse toResponse(Ticket ticket) {

        TicketResponse response = new TicketResponse();

        response.setId(ticket.getId());
        response.setTicketReference(ticket.getTicketReference());
        response.setSubject(ticket.getSubject());
        response.setDescription(ticket.getDescription());
        response.setStatus(ticket.getStatus());
        response.setRootCause(ticket.getRootCause());
        response.setResolutionSummary(ticket.getResolutionSummary());
        response.setAssignedAt(ticket.getAssignedAt());
        response.setFirstResponseAt(ticket.getFirstResponseAt());
        response.setDueAt(ticket.getDueAt());
        response.setResolvedAt(ticket.getResolvedAt());
        response.setClosedAt(ticket.getClosedAt());
        response.setSlaBreached(ticket.isSlaBreached());
        response.setReopenCount(ticket.getReopenCount());

        if(ticket.getClient()!=null){
            response.setClientId(ticket.getClient().getId());
            response.setClientName(ticket.getClient().getCompanyName());
        }

        if(ticket.getClientSystem()!=null){
            response.setClientSystemId(ticket.getClientSystem().getId());
            response.setClientSystemName(ticket.getClientSystem().getSystemName());
        }

        if(ticket.getCategory()!=null){
            response.setCategoryId(ticket.getCategory().getId());
            response.setCategoryName(ticket.getCategory().getName());
        }

        if(ticket.getPriority()!=null){
            response.setPriorityId(ticket.getPriority().getId());
            response.setPriorityName(ticket.getPriority().getName());
        }

        if(ticket.getAssignedStaff()!=null){
            response.setAssignedStaffId(ticket.getAssignedStaff().getId());
            response.setAssignedStaffName(ticket.getAssignedStaff().getUser().getFullName());
        }

        if(ticket.getCreatedBy()!=null){
            response.setCreatedById(ticket.getCreatedBy().getId());
            response.setCreatedByName(ticket.getCreatedBy().getFullName());
        }

        if(ticket.getSlaPolicy()!=null){
            response.setSlaPolicyId(ticket.getSlaPolicy().getId());
            response.setSlaPolicyName(ticket.getSlaPolicy().getName());
        }

        response.setCreatedAt(ticket.getCreatedAt());
        response.setUpdatedAt(ticket.getUpdatedAt());

        return response;
    }

    public void updateEntity(TicketRequest request, Ticket ticket){

        ticket.setSubject(request.getSubject());
        ticket.setDescription(request.getDescription());
        ticket.setRootCause(request.getRootCause());
        ticket.setResolutionSummary(request.getResolutionSummary());
    }
}