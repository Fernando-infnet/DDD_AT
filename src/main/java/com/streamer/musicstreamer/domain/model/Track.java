package com.streamer.musicstreamer.domain.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tracks")
public class Track {
    @Id
    private String id;

    private String title;
    private String artist;
    private int durationSeconds;

    public Track() {
        this.id = UUID.randomUUID().toString();
    }

    public Track(String title, String artist, int durationSeconds) {
        this();
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    public Track(String id, String title, String artist, int durationSeconds) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getDurationSeconds() { return durationSeconds; }
}
