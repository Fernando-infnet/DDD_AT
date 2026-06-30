package com.streamer.musicstreamer.domain.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "favorites")
public class Favorite {
    @Id
    private String id;

    private String userId;

    private String trackId;

    public Favorite() { this.id = UUID.randomUUID().toString(); }

    public Favorite(String userId, String trackId) { this(); this.userId = userId; this.trackId = trackId; }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getTrackId() { return trackId; }
}
