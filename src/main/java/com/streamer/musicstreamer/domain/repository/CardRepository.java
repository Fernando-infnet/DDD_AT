package com.streamer.musicstreamer.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.Card;

public interface CardRepository extends JpaRepository<Card, String> {
    List<Card> findByUserId(String userId);
    List<Card> findByUserIdAndActiveTrue(String userId);
}
