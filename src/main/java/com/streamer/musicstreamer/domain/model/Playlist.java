package com.streamer.musicstreamer.domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "playlists")
public class Playlist {
    @Id
    private String id;

    private String userId;

    private String name;

    @ElementCollection
    private List<String> trackIds = new ArrayList<>();

    public Playlist() { this.id = UUID.randomUUID().toString(); }

    public Playlist(String userId, String name) { this(); this.userId = userId; this.name = name; }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public List<String> getTrackIds() { return trackIds; }
    public void addTrack(String trackId) { this.trackIds.add(trackId); }
}
