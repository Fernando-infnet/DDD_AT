package com.streamer.musicstreamer.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.streamer.musicstreamer.domain.model.Playlist;
import com.streamer.musicstreamer.domain.model.Track;
import com.streamer.musicstreamer.domain.repository.PlaylistRepository;
import com.streamer.musicstreamer.domain.repository.TrackRepository;
import com.streamer.musicstreamer.web.dto.PlaylistResponse;

@Service
public class PlaylistService {
    private final PlaylistRepository playlistRepository;
    private final TrackRepository trackRepository;

    public PlaylistService(PlaylistRepository playlistRepository, TrackRepository trackRepository) {
        this.playlistRepository = playlistRepository;
        this.trackRepository = trackRepository;
    }

    public PlaylistResponse createPlaylist(String userId, String name) {
        Playlist p = new Playlist(userId, name);
        playlistRepository.save(p);
        return toResponse(p);
    }

    public PlaylistResponse addTrack(String playlistId, String trackId) {
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow();
        playlist.addTrack(trackId);
        playlistRepository.save(playlist);
        return toResponse(playlist);
    }

    public PlaylistResponse getPlaylist(String playlistId) {
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow();
        return toResponse(playlist);
    }

    private PlaylistResponse toResponse(Playlist playlist) {
        List<Track> tracks = trackRepository.findAllById(playlist.getTrackIds());
        int totalSeconds = tracks.stream().mapToInt(Track::getDurationSeconds).sum();
        int totalMinutes = (int) Math.ceil(totalSeconds / 60.0);
        return new PlaylistResponse(playlist.getId(), playlist.getUserId(), playlist.getName(), playlist.getTrackIds(), totalMinutes);
    }
}
