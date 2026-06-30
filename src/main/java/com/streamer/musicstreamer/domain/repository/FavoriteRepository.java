package com.streamer.musicstreamer.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.Favorite;

public interface FavoriteRepository extends JpaRepository<Favorite, String> {
    List<Favorite> findByUserId(String userId);
}
