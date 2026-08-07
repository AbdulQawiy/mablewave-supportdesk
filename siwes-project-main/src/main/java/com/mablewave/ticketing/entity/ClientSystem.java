package com.mablewave.ticketing.entity;

import com.mablewave.ticketing.entity.enums.SystemStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "client_systems",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_client_systems_client_name",
                        columnNames = {"client_id", "system_name"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class ClientSystem extends BaseEntity {

    @Column(
            name = "system_name",
            nullable = false,
            length = 180
    )
    private String systemName;

    @Column(name = "description", length = 1000)
    private String description;

    @Column(name = "environment", length = 50)
    private String environment;

    @Column(name = "application_url", length = 500)
    private String applicationUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private SystemStatus status = SystemStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
}