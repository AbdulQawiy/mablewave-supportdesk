package com.mablewave.ticketing.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SlaPolicyRequest {

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotNull
    @Positive
    private Integer firstResponseMinutes;

    @NotNull
    @Positive
    private Integer resolutionMinutes;

    @NotNull
    @Positive
    private Integer warningBeforeMinutes;

    private boolean pauseWhenWaitingForCustomer;

    private boolean active;

    private Long priorityId;

    private Long categoryId;
}