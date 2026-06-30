package com.streamer.musicstreamer.domain.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.streamer.musicstreamer.domain.model.Card;
import com.streamer.musicstreamer.domain.model.Subscription;
import com.streamer.musicstreamer.domain.model.User;
import com.streamer.musicstreamer.domain.repository.CardRepository;
import com.streamer.musicstreamer.domain.repository.SubscriptionRepository;
import com.streamer.musicstreamer.domain.repository.UserRepository;

@Service
public class AccountDomainService implements AccountServicePort {
    private final UserRepository userRepository;
    private final CardRepository cardRepository;
    private final SubscriptionRepository subscriptionRepository;

    public AccountDomainService(UserRepository userRepository, CardRepository cardRepository, SubscriptionRepository subscriptionRepository) {
        this.userRepository = userRepository;
        this.cardRepository = cardRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    @Override
    public User createAccount(String name) {
        User user = new User(name);
        return userRepository.save(user);
    }

    @Override
    public Card attachCardToUser(String userId, String cardNumber, LocalDate expiry) {
        Card card = new Card(userId, cardNumber, expiry);
        return cardRepository.save(card);
    }

    @Override
    public Subscription createSubscription(String userId, String plan) {
        List<Subscription> active = subscriptionRepository.findByUserIdAndActiveTrue(userId);
        if (!active.isEmpty()) throw new IllegalStateException("user-already-has-active-plan");
        Subscription s = new Subscription(userId, plan);
        return subscriptionRepository.save(s);
    }

    @Override
    public Subscription renewSubscription(String subscriptionId) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId).orElseThrow();
        subscription.renew();
        return subscriptionRepository.save(subscription);
    }
}
