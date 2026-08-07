package com.mablewave.ticketing.service;

import com.mablewave.ticketing.dto.request.TicketAttachmentRequest;
import com.mablewave.ticketing.dto.response.TicketAttachmentResponse;

import java.util.List;

public interface TicketAttachmentService {

    TicketAttachmentResponse uploadAttachment(TicketAttachmentRequest request);

    TicketAttachmentResponse getAttachment(Long id);

    List<TicketAttachmentResponse> getTicketAttachments(Long ticketId);

    void deleteAttachment(Long id);
}