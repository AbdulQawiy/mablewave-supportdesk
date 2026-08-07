package com.mablewave.ticketing.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TicketAttachmentResponse {

    private Long id;

    private String originalFilename;

    private String storedFilename;

    private String storagePath;

    private String contentType;

    private Long fileSizeBytes;

    private Long ticketId;

    private String ticketReference;

    private Long uploadedById;

    private String uploadedByName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}