package com.hometutor.auth;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ProSubscriptionService {

    private final ProSubscriptionRepository repository;

    public ProSubscriptionService(ProSubscriptionRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProSubscription createSubscription(ProSubscriptionRequest req) {
        ProSubscription s = new ProSubscription();

        // Prefer storing the real userId if provided; if not, store the email
        // in both fields where possible so lookups are simpler.
        String userId = req.getUserId();
        String email = req.getEmail();

        if ((userId == null || userId.isBlank()) && email != null && !email.isBlank()) {
            // No explicit userId — set userId to email so repository.findByUserId can still match
            userId = email;
        }

        s.setUserId(userId);
        s.setEmail(email);
        s.setName(req.getName());
        s.setPlan(req.getPlan());
        s.setBilling(req.getBilling());
        s.setAmount(req.getAmount());
        s.setPaymentReference(req.getPaymentReference());
        s.setStartedAt(Instant.now());

        // Example: set expiry depending on billing
        if ("yearly".equalsIgnoreCase(req.getBilling())) {
            s.setExpiresAt(Instant.now().plus(365, ChronoUnit.DAYS));
        } else {
            s.setExpiresAt(Instant.now().plus(30, ChronoUnit.DAYS));
        }

        // optional: store request source / metadata
        s.setMetadata("source=" + req.getSource());

        return repository.save(s);
    }

    /**
     * Try to find subscriptions by userId first; if none found, try by email.
     * This makes lookup robust whether the subscription row saved userId or only email.
     */
    public List<ProSubscription> getSubscriptionsForUser(String userIdOrEmail) {
        if (userIdOrEmail == null) return List.of();

        // try as userId first
        List<ProSubscription> list = repository.findByUserId(userIdOrEmail);
        if (list != null && !list.isEmpty()) {
            return list;
        }

        // fallback: try as email
        list = repository.findByEmail(userIdOrEmail);
        return list == null ? List.of() : list;
    }
}