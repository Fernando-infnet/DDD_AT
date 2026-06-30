package com.streamer.musicstreamer.web.dto;

import com.streamer.musicstreamer.domain.model.Card;

public class CardResponse {
    private String id;
    private String number;
    private boolean active;

    public CardResponse() {
    }

    public CardResponse(String id, String number, boolean active) {
        this.id = id;
        this.number = number;
        this.active = active;
    }

    public static CardResponse from(Card card) {
        return new CardResponse(card.getId(), card.getNumber(), card.isActive());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
