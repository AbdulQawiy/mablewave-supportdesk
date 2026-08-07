package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.ClientStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ClientResponse {

    private Long id;

    private String companyName;

    private String contactPerson;

    private String email;

    private String phoneNumber;

    private String address;

    private ClientStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}