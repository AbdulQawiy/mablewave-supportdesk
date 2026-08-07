package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.TicketAttachmentRequest;
import com.mablewave.ticketing.dto.response.TicketAttachmentResponse;
import com.mablewave.ticketing.entity.TicketAttachment;
import org.springframework.stereotype.Component;

@Component
public class TicketAttachmentMapper {

    public TicketAttachment toEntity(TicketAttachmentRequest request){

        TicketAttachment attachment = new TicketAttachment();

        attachment.setOriginalFilename(request.getOriginalFilename());
        attachment.setStoredFilename(request.getStoredFilename());
        attachment.setStoragePath(request.getStoragePath());
        attachment.setContentType(request.getContentType());
        attachment.setFileSizeBytes(request.getFileSizeBytes());

        return attachment;
    }

    public TicketAttachmentResponse toResponse(TicketAttachment attachment){

        TicketAttachmentResponse response = new TicketAttachmentResponse();

        response.setId(attachment.getId());
        response.setOriginalFilename(attachment.getOriginalFilename());
        response.setStoredFilename(attachment.getStoredFilename());
        response.setStoragePath(attachment.getStoragePath());
        response.setContentType(attachment.getContentType());
        response.setFileSizeBytes(attachment.getFileSizeBytes());

        if (attachment.getTicket() != null) {
            response.setTicketId(attachment.getTicket().getId());
            response.setTicketReference(
                    attachment.getTicket().getTicketReference()
            );
        }

        if (attachment.getUploadedBy() != null) {
            response.setUploadedById(attachment.getUploadedBy().getId());
            response.setUploadedByName(
                    attachment.getUploadedBy().getFullName()
            );
        }

        response.setCreatedAt(attachment.getCreatedAt());
        response.setUpdatedAt(attachment.getUpdatedAt());

        return response;
    }
}