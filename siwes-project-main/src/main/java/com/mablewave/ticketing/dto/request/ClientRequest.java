package com.mablewave.ticketing.dto.request;

import com.mablewave.ticketing.entity.enums.ClientStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientRequest {

    @NotBlank
    @Size(max = 180)
    private String companyName;

    @Size(max = 150)
    private String contactPerson;

    @NotBlank
    @Email
    @Size(max = 150)
    private String email;

    @Size(max = 30)
    private String phoneNumber;

    @Size(max = 500)
    private String address;

    @NotNull
    private ClientStatus status;
}