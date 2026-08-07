package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.CommentVisibility;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TicketCommentResponse {

    private Long id;

    private String message;

    private CommentVisibility visibility;

    private boolean edited;

    private Long ticketId;

    private String ticketReference;

    private Long authorId;

    private String authorName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}