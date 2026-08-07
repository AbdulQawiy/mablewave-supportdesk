package com.mablewave.ticketing.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "priorities")
@Getter
@Setter
@NoArgsConstructor
public class Priority extends BaseEntity {

    @Column(
            name = "code",
            nullable = false,
            unique = true,
            length = 30
    )
    private String code;

    @Column(
            name = "name",
            nullable = false,
            unique = true,
            length = 60
    )
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "rank_order", nullable = false)
    private Integer rankOrder;

    @Column(name = "active", nullable = false)
    private boolean active = true;
}