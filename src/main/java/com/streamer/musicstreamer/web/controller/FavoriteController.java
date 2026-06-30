package com.streamer.musicstreamer.web.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.streamer.musicstreamer.domain.model.Favorite;
import com.streamer.musicstreamer.domain.repository.FavoriteRepository;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {
    private final FavoriteRepository favoriteRepository;

    public FavoriteController(FavoriteRepository favoriteRepository) { this.favoriteRepository = favoriteRepository; }

    @PostMapping("/{userId}")
    public ResponseEntity<Favorite> favoriteTrack(@PathVariable String userId, @RequestParam String trackId) {
        Favorite f = new Favorite(userId, trackId);
        favoriteRepository.save(f);
        return ResponseEntity.created(URI.create("/api/favorites/" + f.getId())).body(f);
    }
}
