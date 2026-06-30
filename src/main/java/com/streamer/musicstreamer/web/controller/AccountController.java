package com.streamer.musicstreamer.web.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.streamer.musicstreamer.domain.model.Card;
import com.streamer.musicstreamer.domain.model.Subscription;
import com.streamer.musicstreamer.domain.model.User;
import com.streamer.musicstreamer.domain.service.AccountServicePort;
import com.streamer.musicstreamer.web.dto.AttachCardRequest;
import com.streamer.musicstreamer.web.dto.CardResponse;
import com.streamer.musicstreamer.web.dto.CreateSubscriptionRequest;
import com.streamer.musicstreamer.web.dto.CreateUserRequest;
import com.streamer.musicstreamer.web.dto.SubscriptionResponse;
import com.streamer.musicstreamer.web.dto.UserResponse;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountServicePort accountService;

    public AccountController(AccountServicePort accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createAccount(@Validated @RequestBody CreateUserRequest req) {
        User u = accountService.createAccount(req.getName());
        return ResponseEntity.created(URI.create("/api/accounts/" + u.getId())).body(UserResponse.from(u));
    }

    @PostMapping("/{userId}/card")
    public ResponseEntity<CardResponse> attachCard(@PathVariable String userId, @Validated @RequestBody AttachCardRequest req) {
        Card c = accountService.attachCardToUser(userId, req.getNumber(), req.getExpiry());
        return ResponseEntity.ok(CardResponse.from(c));
    }

    @PostMapping("/{userId}/subscription")
    public ResponseEntity<SubscriptionResponse> createSubscription(@PathVariable String userId, @Validated @RequestBody CreateSubscriptionRequest req) {
        Subscription s = accountService.createSubscription(userId, req.getPlan());
        return ResponseEntity.ok(SubscriptionResponse.from(s));
    }

    @PostMapping("/{userId}/subscription/{subscriptionId}/renew")
    public ResponseEntity<SubscriptionResponse> renewSubscription(@PathVariable String userId, @PathVariable String subscriptionId) {
        Subscription s = accountService.renewSubscription(subscriptionId);
        return ResponseEntity.ok(SubscriptionResponse.from(s));
    }
}
