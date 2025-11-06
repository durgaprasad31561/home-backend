package com.hometutor.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/pro")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"}, allowCredentials = "true")
public class ProSubscriptionController {

    private final ProSubscriptionService subscriptionService;

    public ProSubscriptionController(ProSubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    /**
     * GET /api/pro/my-subscriptions?userId=...
     * Accepts userId or email (if userId not provided, email will be used to try a lookup).
     */
    @GetMapping("/my-subscriptions")
    public ResponseEntity<List<ProSubscription>> getMySubscriptions(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String email) {

        String lookup = (userId != null && !userId.isBlank()) ? userId : email;
        if (lookup == null || lookup.isBlank()) {
            // return empty list or 400 — choose one; here we return empty list for UX
            return ResponseEntity.ok(List.of());
        }

        List<ProSubscription> subscriptions = subscriptionService.getSubscriptionsForUser(lookup);
        return ResponseEntity.ok(subscriptions);
    }

    @PostMapping("/check-subscription")
    public ResponseEntity<Boolean> checkSubscription(@RequestBody ProSubscriptionRequest request) {
        List<ProSubscription> subscriptions = subscriptionService.getSubscriptionsForUser(
            request.getUserId() != null ? request.getUserId() : request.getEmail()
        );
        boolean hasActiveSub = subscriptions.stream()
            .anyMatch(sub -> sub.getExpiresAt().isAfter(Instant.now()));
        return ResponseEntity.ok(hasActiveSub);
    }

    /**
     * Existing mapping for creating subscriptions
     */
    @PostMapping("/subscriptions")
    public ResponseEntity<ProSubscription> createSubscription(@RequestBody ProSubscriptionRequest request) {
        ProSubscription subscription = subscriptionService.createSubscription(request);
        return ResponseEntity.ok(subscription);
    }

    /**
     * Compatibility endpoint - some frontends call /api/pro/subscribe
     * Delegate to the same createSubscription logic.
     */
    @PostMapping("/subscribe")
    public ResponseEntity<ProSubscription> subscribe(@RequestBody ProSubscriptionRequest request) {
        // simply reuse the same create flow
        ProSubscription subscription = subscriptionService.createSubscription(request);
        return ResponseEntity.ok(subscription);
    }
}