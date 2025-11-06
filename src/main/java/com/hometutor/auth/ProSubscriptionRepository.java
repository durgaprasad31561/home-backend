package com.hometutor.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProSubscriptionRepository extends JpaRepository<ProSubscription, Long> {
    List<ProSubscription> findByUserId(String userId);

    // New: allow lookup by email as well
    List<ProSubscription> findByEmail(String email);
}