package com.streamer.musicstreamer.web.dto;

import com.streamer.musicstreamer.domain.model.Subscription;

public class SubscriptionResponse {
    private String id;
    private String plan;
    private boolean active;
    private String userId;
    private java.time.LocalDateTime renewalDate;

    public SubscriptionResponse() {
    }

    public SubscriptionResponse(String id, String plan, boolean active, String userId, java.time.LocalDateTime renewalDate) {
        this.id = id;
        this.plan = plan;
        this.active = active;
        this.userId = userId;
        this.renewalDate = renewalDate;
    }

    public static SubscriptionResponse from(Subscription subscription) {
        return new SubscriptionResponse(subscription.getId(), subscription.getPlan(), subscription.isActive(), subscription.getUserId(), subscription.getRenewalDate());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public java.time.LocalDateTime getRenewalDate() {
        return renewalDate;
    }

    public void setRenewalDate(java.time.LocalDateTime renewalDate) {
        this.renewalDate = renewalDate;
    }
}
