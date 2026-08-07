package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.SystemStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientSystemRequest {

    @NotBlank
    @Size(max = 180)
    private String systemName;

    @Size(max = 1000)
    private String description;

    @Size(max = 50)
    private String environment;

    @Size(max = 500)
    private String applicationUrl;

    @NotNull
    private SystemStatus status;

    @NotNull
    private Long clientId;
}