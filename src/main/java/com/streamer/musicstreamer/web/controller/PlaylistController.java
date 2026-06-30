package com.streamer.musicstreamer.web.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.streamer.musicstreamer.domain.service.PlaylistService;
import com.streamer.musicstreamer.web.dto.PlaylistResponse;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {
    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<PlaylistResponse> createPlaylist(@PathVariable String userId, @RequestParam String name) {
        PlaylistResponse response = playlistService.createPlaylist(userId, name);
        return ResponseEntity.created(URI.create("/api/playlists/" + response.getId())).body(response);
    }

    @PostMapping("/{userId}/{playlistId}/tracks")
    public ResponseEntity<PlaylistResponse> addTrack(@PathVariable String userId, @PathVariable String playlistId, @RequestParam String trackId) {
        PlaylistResponse response = playlistService.addTrack(playlistId, trackId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/{playlistId}")
    public ResponseEntity<PlaylistResponse> getPlaylist(@PathVariable String userId, @PathVariable String playlistId) {
        PlaylistResponse response = playlistService.getPlaylist(playlistId);
        return ResponseEntity.ok(response);
    }
}
