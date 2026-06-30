package com.streamer.musicstreamer.web.dto;

import java.util.List;

public class PlaylistResponse {
    private String id;
    private String userId;
    private String name;
    private List<String> trackIds;
    private int totalMinutes;

    public PlaylistResponse(String id, String userId, String name, List<String> trackIds, int totalMinutes) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.trackIds = trackIds;
        this.totalMinutes = totalMinutes;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public List<String> getTrackIds() { return trackIds; }
    public int getTotalMinutes() { return totalMinutes; }
}
