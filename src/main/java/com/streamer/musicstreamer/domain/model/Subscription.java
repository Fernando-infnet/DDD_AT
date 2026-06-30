package com.streamer.musicstreamer.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subscriptions")
public class Subscription {
    @Id
    private String id;

    private String userId;

    private String plan;

    private boolean active;

    private LocalDateTime startedAt;
    private LocalDateTime renewalDate;

    public Subscription() { this.id = UUID.randomUUID().toString(); }

    public Subscription(String userId, String plan) {
        this();
        this.userId = userId;
        this.plan = plan;
        this.active = true;
        this.startedAt = LocalDateTime.now();
        this.renewalDate = this.startedAt.plusMonths(1);
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getPlan() { return plan; }
    public boolean isActive() { return active; }
    public LocalDateTime getRenewalDate() { return renewalDate; }
    public void cancel() { this.active = false; }
    public void renew() {
        this.startedAt = LocalDateTime.now();
        this.renewalDate = this.startedAt.plusMonths(1);
        this.active = true;
    }
}
