package com.mablewave.ticketing.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sla_policies")
@Getter
@Setter
@NoArgsConstructor
public class SlaPolicy extends BaseEntity {

    @Column(
            name = "name",
            nullable = false,
            unique = true,
            length = 150
    )
    private String name;

    @Column(
            name = "first_response_minutes",
            nullable = false
    )
    private Integer firstResponseMinutes;

    @Column(
            name = "resolution_minutes",
            nullable = false
    )
    private Integer resolutionMinutes;

    @Column(
            name = "warning_before_minutes",
            nullable = false
    )
    private Integer warningBeforeMinutes;

    @Column(
            name = "pause_when_waiting_for_customer",
            nullable = false
    )
    private boolean pauseWhenWaitingForCustomer = true;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "priority_id")
    private Priority priority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;
}