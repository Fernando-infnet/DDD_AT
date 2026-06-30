package com.streamer.musicstreamer.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {
    List<Subscription> findByUserIdAndActiveTrue(String userId);
}
