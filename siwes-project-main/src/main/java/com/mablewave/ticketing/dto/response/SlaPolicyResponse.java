package com.mablewave.ticketing.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SlaPolicyResponse {

    private Long id;

    private String name;

    private Integer firstResponseMinutes;

    private Integer resolutionMinutes;

    private Integer warningBeforeMinutes;

    private boolean pauseWhenWaitingForCustomer;

    private boolean active;

    private Long priorityId;

    private String priorityName;

    private Long categoryId;

    private String categoryName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}