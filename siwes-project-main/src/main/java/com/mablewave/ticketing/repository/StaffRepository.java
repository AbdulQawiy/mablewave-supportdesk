package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.Staff;
import com.mablewave.ticketing.entity.enums.StaffStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByEmployeeNumber(String employeeNumber);

    Optional<Staff> findByUserId(Long userId);

    boolean existsByEmployeeNumber(String employeeNumber);

    boolean existsByUserId(Long userId);

    List<Staff> findByStatus(StaffStatus status);

    List<Staff> findByAvailableTrue();

    List<Staff> findByAvailableTrueAndStatus(StaffStatus status);

    List<Staff> findByDepartmentIgnoreCase(String department);

    List<Staff> findByDepartmentIgnoreCaseAndStatus(
            String department,
            StaffStatus status
    );
}