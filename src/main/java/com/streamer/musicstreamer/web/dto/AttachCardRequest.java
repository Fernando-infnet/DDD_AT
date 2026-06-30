package com.streamer.musicstreamer.web.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AttachCardRequest {
    @NotBlank
    private String number;

    @NotNull
    private LocalDate expiry;

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public LocalDate getExpiry() { return expiry; }
    public void setExpiry(LocalDate expiry) { this.expiry = expiry; }
}
