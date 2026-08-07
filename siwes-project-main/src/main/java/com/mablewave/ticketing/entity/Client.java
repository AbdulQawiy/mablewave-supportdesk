package com.mablewave.ticketing.entity;

import com.mablewave.ticketing.entity.enums.ClientStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "clients",
        indexes = {
                @Index(
                        name = "idx_clients_company_name",
                        columnList = "company_name"
                ),
                @Index(
                        name = "idx_clients_email",
                        columnList = "email"
                ),
                @Index(
                        name = "idx_clients_status",
                        columnList = "status"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Client extends BaseEntity {

    @Column(
            name = "company_name",
            nullable = false,
            length = 180
    )
    private String companyName;

    @Column(name = "contact_person", length = 150)
    private String contactPerson;

    @Column(
            name = "email",
            nullable = false,
            unique = true,
            length = 150
    )
    private String email;

    @Column(name = "phone_number", length = 30)
    private String phoneNumber;

    @Column(name = "address", length = 500)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ClientStatus status = ClientStatus.ACTIVE;
}