package com.mablewave.ticketing.dto.response;

import com.mablewave.ticketing.entity.enums.UserStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
public class UserResponse {

    private Long id;

    private String fullName;

    private String email;

    private String phoneNumber;

    private UserStatus status;

    private LocalDateTime lastLoginAt;

    private LocalDateTime passwordChangedAt;

    private Set<String> roles;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}