package com.streamer.musicstreamer.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.Playlist;

public interface PlaylistRepository extends JpaRepository<Playlist, String> {
    List<Playlist> findByUserId(String userId);
}
