package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.entity.enums.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
    List<User> findByStatus(UserStatus status);
    List<User> findByFullNameContainingIgnoreCase(String fullName);
}
