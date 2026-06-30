package com.streamer.musicstreamer.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.User;

public interface UserRepository extends JpaRepository<User, String> {
}
