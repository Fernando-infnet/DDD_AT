package com.streamer.musicstreamer.web.dto;

import com.streamer.musicstreamer.domain.model.User;

public class UserResponse {
    private String id;
    private String name;

    public UserResponse() {
    }

    public UserResponse(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
