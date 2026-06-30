package com.streamer.musicstreamer.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.Track;

public interface TrackRepository extends JpaRepository<Track, String> {
}
