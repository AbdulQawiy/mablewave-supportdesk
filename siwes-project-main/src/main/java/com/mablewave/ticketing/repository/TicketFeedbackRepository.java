package com.mablewave.ticketing.repository;

import com.mablewave.ticketing.entity.TicketFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TicketFeedbackRepository
        extends JpaRepository<TicketFeedback, Long> {

    Optional<TicketFeedback> findByTicketId(Long ticketId);

    boolean existsByTicketId(Long ticketId);

    List<TicketFeedback> findBySubmittedById(Long userId);

    List<TicketFeedback> findBySatisfiedTrue();

    List<TicketFeedback> findBySatisfiedFalse();

    List<TicketFeedback> findByRating(Integer rating);

    @Query("""
           SELECT AVG(tf.rating)
           FROM TicketFeedback tf
           """)
    Double findAverageRating();
}