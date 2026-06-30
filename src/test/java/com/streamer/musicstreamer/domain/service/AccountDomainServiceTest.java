package com.streamer.musicstreamer.domain.service;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.streamer.musicstreamer.domain.model.Subscription;
import com.streamer.musicstreamer.domain.repository.SubscriptionRepository;
import com.streamer.musicstreamer.domain.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class AccountDomainServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    SubscriptionRepository subscriptionRepository;

    @Mock
    com.streamer.musicstreamer.domain.repository.CardRepository cardRepository; // keep constructor signature compatibility

    @InjectMocks
    AccountDomainService accountDomainService;

    @Test
    void shouldActivateSubscription() {
        when(subscriptionRepository.findByUserIdAndActiveTrue("user-1")).thenReturn(Collections.emptyList());

        Subscription s = new Subscription("user-1", "premium");
        when(subscriptionRepository.save(org.mockito.ArgumentMatchers.any())).thenReturn(s);

        Subscription saved = accountDomainService.createSubscription("user-1", "premium");
        assertEquals("user-1", saved.getUserId());
        assertEquals("premium", saved.getPlan());
    }

    @Test
    void shouldRejectWhenAlreadyHasPlan() {
        when(subscriptionRepository.findByUserIdAndActiveTrue("user-1")).thenReturn(Collections.singletonList(new Subscription("user-1", "basic")));

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> accountDomainService.createSubscription("user-1", "premium"));
        assertEquals("user-already-has-active-plan", ex.getMessage());
    }
}
