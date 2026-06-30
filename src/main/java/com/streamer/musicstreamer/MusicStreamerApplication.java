package com.streamer.musicstreamer;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.streamer.musicstreamer.domain.model.Track;
import com.streamer.musicstreamer.domain.repository.TrackRepository;

@SpringBootApplication
public class MusicStreamerApplication {
    public static void main(String[] args) {
        SpringApplication.run(MusicStreamerApplication.class, args);
    }

    @Bean
    public CommandLineRunner seedTracks(TrackRepository trackRepository) {
        return args -> {
            if (trackRepository.count() == 0) {
                List<Track> tracks = List.of(
                    new Track("1", "Creep", "Radiohead", 238),
                    new Track("2", "Karma Police", "Radiohead", 264),
                    new Track("3", "Billie Jean", "Michael Jackson", 294),
                    new Track("4", "Helena", "My Chemical Romance", 246),
                    new Track("5", "American Idiot", "Green Day", 176)
                );
                trackRepository.saveAll(tracks);
            }
        };
    }
}
