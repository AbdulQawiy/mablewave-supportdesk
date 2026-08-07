package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.TicketAssignmentRequest;
import com.mablewave.ticketing.dto.response.TicketAssignmentResponse;
import com.mablewave.ticketing.entity.TicketAssignment;
import org.springframework.stereotype.Component;

@Component
public class TicketAssignmentMapper {

    public TicketAssignment toEntity(TicketAssignmentRequest request){

        TicketAssignment assignment = new TicketAssignment();

        assignment.setAssignmentType(request.getAssignmentType());
        assignment.setReason(request.getReason());

        return assignment;
    }

    public TicketAssignmentResponse toResponse(TicketAssignment assignment){

        TicketAssignmentResponse response = new TicketAssignmentResponse();

        response.setId(assignment.getId());
        response.setAssignmentType(assignment.getAssignmentType());
        response.setReason(assignment.getReason());
        response.setAssignedAt(assignment.getAssignedAt());
        response.setUnassignedAt(assignment.getUnassignedAt());

        if (assignment.getTicket() != null) {
            response.setTicketId(assignment.getTicket().getId());
            response.setTicketReference(assignment.getTicket().getTicketReference());
        }

        if (assignment.getPreviousStaff() != null) {
            response.setPreviousStaffId(assignment.getPreviousStaff().getId());
            response.setPreviousStaffName(
                    assignment.getPreviousStaff().getUser().getFullName()
            );
        }

        if (assignment.getAssignedStaff() != null) {
            response.setAssignedStaffId(assignment.getAssignedStaff().getId());
            response.setAssignedStaffName(
                    assignment.getAssignedStaff().getUser().getFullName()
            );
        }

        if (assignment.getAssignedBy() != null) {
            response.setAssignedById(assignment.getAssignedBy().getId());
            response.setAssignedByName(
                    assignment.getAssignedBy().getFullName()
            );
        }

        response.setCreatedAt(assignment.getCreatedAt());
        response.setUpdatedAt(assignment.getUpdatedAt());

        return response;
    }
}