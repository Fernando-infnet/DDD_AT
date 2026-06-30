package com.streamer.musicstreamer.web.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.streamer.musicstreamer.domain.model.Transaction;

public class TransactionResponse {
    private String id;
    private String userId;
    private BigDecimal amount;
    private String merchant;
    private LocalDateTime createdAt;

    public TransactionResponse() {
    }

    public TransactionResponse(String id, String userId, BigDecimal amount, String merchant, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.merchant = merchant;
        this.createdAt = createdAt;
    }

    public static TransactionResponse from(Transaction transaction) {
        return new TransactionResponse(
            transaction.getId(),
            transaction.getUserId(),
            transaction.getAmount(),
            transaction.getMerchant(),
            transaction.getCreatedAt()
        );
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMerchant() {
        return merchant;
    }

    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
