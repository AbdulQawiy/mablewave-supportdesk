package com.mablewave.ticketing.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class RoleResponse {

    private Long id;

    private String name;

    private String description;

    private boolean active;

    private Set<String> permissions;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}