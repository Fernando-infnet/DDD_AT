package com.streamer.musicstreamer.domain.model;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cards")
public class Card {
    @Id
    private String id;

    private String userId;

    private String number;

    private LocalDate expiry;

    private boolean active = true;

    public Card() { this.id = UUID.randomUUID().toString(); }

    public Card(String userId, String number, LocalDate expiry) {
        this();
        this.userId = userId;
        this.number = number;
        this.expiry = expiry;
        this.active = true;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getNumber() { return number; }
    public LocalDate getExpiry() { return expiry; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
