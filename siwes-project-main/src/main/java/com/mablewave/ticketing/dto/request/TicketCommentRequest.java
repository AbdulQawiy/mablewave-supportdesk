package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.CommentVisibility;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketCommentRequest {

    @NotBlank
    private String message;

    @NotNull
    private CommentVisibility visibility;

    @NotNull
    private Long ticketId;

    @NotNull
    private Long authorId;
}