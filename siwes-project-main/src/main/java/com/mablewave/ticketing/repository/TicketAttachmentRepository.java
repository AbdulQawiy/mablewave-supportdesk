package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.TicketAttachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TicketAttachmentRepository
        extends JpaRepository<TicketAttachment, Long> {

    List<TicketAttachment> findByTicketIdOrderByCreatedAtDesc(
            Long ticketId
    );

    List<TicketAttachment> findByUploadedById(
            Long uploadedByUserId
    );

    Optional<TicketAttachment> findByStoredFilename(
            String storedFilename
    );

    long countByTicketId(Long ticketId);

    void deleteByTicketId(Long ticketId);
}