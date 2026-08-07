package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.Client;
import com.mablewave.ticketing.entity.enums.ClientStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    List<Client> findByStatus(ClientStatus status);

    List<Client> findByCompanyNameContainingIgnoreCase(String companyName);

    List<Client> findByContactPersonContainingIgnoreCase(
            String contactPerson
    );
}