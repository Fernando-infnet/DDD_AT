package com.streamer.musicstreamer.repository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.streamer.musicstreamer.domain.model.Favorite;
import com.streamer.musicstreamer.domain.repository.FavoriteRepository;

@DataJpaTest
class FavoriteRepositoryTest {

    @Autowired
    FavoriteRepository favoriteRepository;

    @Test
    void shouldFavoriteSong() {
        Favorite f = new Favorite("user-1", "track-1");
        favoriteRepository.save(f);

        List<Favorite> list = favoriteRepository.findByUserId("user-1");
        assertEquals(1, list.size());
        assertEquals("track-1", list.get(0).getTrackId());
    }
}
