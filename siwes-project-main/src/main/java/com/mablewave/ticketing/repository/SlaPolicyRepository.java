package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.SlaPolicy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SlaPolicyRepository
        extends JpaRepository<SlaPolicy, Long> {

    Optional<SlaPolicy> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    List<SlaPolicy> findByActiveTrue();

    List<SlaPolicy> findByPriorityId(Long priorityId);

    List<SlaPolicy> findByCategoryId(Long categoryId);

    Optional<SlaPolicy> findFirstByPriorityIdAndCategoryIdAndActiveTrue(
            Long priorityId,
            Long categoryId
    );

    Optional<SlaPolicy> findFirstByPriorityIdAndActiveTrue(
            Long priorityId
    );
}