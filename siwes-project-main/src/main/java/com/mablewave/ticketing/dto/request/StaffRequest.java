package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.StaffStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffRequest {

    @Size(max = 50)
    private String employeeNumber;

    @Size(max = 100)
    private String department;

    @Size(max = 100)
    private String jobTitle;

    private boolean available;

    @NotNull
    private StaffStatus status;

    @NotNull
    private Long userId;
}