package com.streamer.musicstreamer.web.dto;

import jakarta.validation.constraints.NotBlank;

public class FavoriteTrackRequest {
    @NotBlank
    private String trackId;

    public String getTrackId() {
        return trackId;
    }

    public void setTrackId(String trackId) {
        this.trackId = trackId;
    }
}
