package com.hometutor.auth;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "pro_subscriptions")
public class ProSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // optional: reference to application user id (string to be flexible)
    @Column(name = "user_id", length = 100)
    private String userId;

    @Column(name = "email", length = 180)
    private String email;

    @Column(name = "full_name", length = 180)
    private String name;

    @Column(name = "plan", length = 50)
    private String plan; // e.g. "pro"

    @Column(name = "billing", length = 50)
    private String billing; // "monthly" or "yearly"

    @Column(name = "amount")
    private Integer amount; // store as full units (or cents depending on your convention)

    @Column(name = "payment_reference", length = 200)
    private String paymentReference;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @Column(name = "metadata", length = 1000)
    private String metadata;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public ProSubscription() {}

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPlan() { return plan; }
    public void setPlan(String plan) { this.plan = plan; }

    public String getBilling() { return billing; }
    public void setBilling(String billing) { this.billing = billing; }

    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }

    public String getPaymentReference() { return paymentReference; }
    public void setPaymentReference(String paymentReference) { this.paymentReference = paymentReference; }

    public Instant getStartedAt() { return startedAt; }
    public void setStartedAt(Instant startedAt) { this.startedAt = startedAt; }

    public Instant getExpiresAt() { return expiresAt; }
    public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }

    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}