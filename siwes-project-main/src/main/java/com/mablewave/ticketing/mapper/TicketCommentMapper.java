package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.TicketCommentRequest;
import com.mablewave.ticketing.dto.response.TicketCommentResponse;
import com.mablewave.ticketing.entity.TicketComment;
import org.springframework.stereotype.Component;

@Component
public class TicketCommentMapper {

    public TicketComment toEntity(TicketCommentRequest request){

        TicketComment comment = new TicketComment();

        comment.setMessage(request.getMessage());
        comment.setVisibility(request.getVisibility());

        return comment;
    }

    public TicketCommentResponse toResponse(TicketComment comment){

        TicketCommentResponse response = new TicketCommentResponse();

        response.setId(comment.getId());
        response.setMessage(comment.getMessage());
        response.setVisibility(comment.getVisibility());
        response.setEdited(comment.isEdited());

        if(comment.getTicket()!=null){
            response.setTicketId(comment.getTicket().getId());
            response.setTicketReference(comment.getTicket().getTicketReference());
        }

        if(comment.getAuthor()!=null){
            response.setAuthorId(comment.getAuthor().getId());
            response.setAuthorName(comment.getAuthor().getFullName());
        }

        response.setCreatedAt(comment.getCreatedAt());
        response.setUpdatedAt(comment.getUpdatedAt());

        return response;
    }
}