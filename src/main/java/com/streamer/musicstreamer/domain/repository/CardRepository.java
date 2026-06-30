package com.streamer.musicstreamer.domain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.Card;

public interface CardRepository extends JpaRepository<Card, String> {
    Optional<Card> findByUserId(String userId);
}
