package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.ClientSystem;
import com.mablewave.ticketing.entity.enums.SystemStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClientSystemRepository
        extends JpaRepository<ClientSystem, Long> {

    List<ClientSystem> findByClientId(Long clientId);

    List<ClientSystem> findByStatus(SystemStatus status);

    List<ClientSystem> findByClientIdAndStatus(
            Long clientId,
            SystemStatus status
    );

    Optional<ClientSystem> findByClientIdAndSystemNameIgnoreCase(
            Long clientId,
            String systemName
    );

    boolean existsByClientIdAndSystemNameIgnoreCase(
            Long clientId,
            String systemName
    );

    List<ClientSystem> findBySystemNameContainingIgnoreCase(
            String systemName
    );
}