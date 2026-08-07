package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.TicketComment;
import com.mablewave.ticketing.entity.enums.CommentVisibility;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketCommentRepository
        extends JpaRepository<TicketComment, Long> {

    List<TicketComment> findByTicketIdOrderByCreatedAtAsc(
            Long ticketId
    );

    List<TicketComment> findByTicketIdAndVisibilityOrderByCreatedAtAsc(
            Long ticketId,
            CommentVisibility visibility
    );

    List<TicketComment> findByAuthorIdOrderByCreatedAtDesc(
            Long authorUserId
    );

    long countByTicketId(Long ticketId);

    void deleteByTicketId(Long ticketId);
}