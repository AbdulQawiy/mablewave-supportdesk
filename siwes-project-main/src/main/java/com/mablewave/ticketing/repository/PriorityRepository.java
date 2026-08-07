package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.Priority;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PriorityRepository extends JpaRepository<Priority, Long> {

    Optional<Priority> findByCodeIgnoreCase(String code);

    Optional<Priority> findByNameIgnoreCase(String name);

    boolean existsByCodeIgnoreCase(String code);

    boolean existsByNameIgnoreCase(String name);

    List<Priority> findByActiveTrueOrderByRankOrderAsc();

    List<Priority> findAllByOrderByRankOrderAsc();
}