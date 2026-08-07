package com.mablewave.ticketing.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketAttachmentRequest {

    @NotBlank
    private String originalFilename;

    @NotBlank
    private String storedFilename;

    @NotBlank
    private String storagePath;

    private String contentType;

    @NotNull
    private Long fileSizeBytes;

    @NotNull
    private Long ticketId;

    @NotNull
    private Long uploadedById;
}