package com.streamer.musicstreamer.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    private String id;

    private String userId;

    private BigDecimal amount;

    private String merchant;

    private LocalDateTime createdAt;

    private String status;

    public Transaction() { this.id = UUID.randomUUID().toString(); }

    public Transaction(String userId, BigDecimal amount, String merchant, String status) {
        this();
        this.userId = userId;
        this.amount = amount;
        this.merchant = merchant;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public BigDecimal getAmount() { return amount; }
    public String getMerchant() { return merchant; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
