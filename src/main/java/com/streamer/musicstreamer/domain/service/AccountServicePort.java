package com.streamer.musicstreamer.domain.service;

import java.time.LocalDate;

import com.streamer.musicstreamer.domain.model.Card;
import com.streamer.musicstreamer.domain.model.Subscription;
import com.streamer.musicstreamer.domain.model.User;

public interface AccountServicePort {
    User createAccount(String name);
    Card attachCardToUser(String userId, String cardNumber, LocalDate expiry);
    Subscription createSubscription(String userId, String plan);
    Subscription renewSubscription(String subscriptionId);
}
