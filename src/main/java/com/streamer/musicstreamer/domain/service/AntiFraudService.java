package com.streamer.musicstreamer.domain.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.streamer.musicstreamer.domain.model.Card;
import com.streamer.musicstreamer.domain.repository.CardRepository;
import com.streamer.musicstreamer.domain.repository.TransactionRepository;

@Service
public class AntiFraudService {
    private final TransactionRepository transactionRepository;
    private final CardRepository cardRepository;
    private final CardValidationService cardValidationService;

    public AntiFraudService(TransactionRepository transactionRepository, CardRepository cardRepository, CardValidationService cardValidationService) {
        this.transactionRepository = transactionRepository;
        this.cardRepository = cardRepository;
        this.cardValidationService = cardValidationService;
    }

    public void validateCard(String userId) {
        Optional<Card> c = cardRepository.findByUserId(userId);
        if (c.isEmpty()) {
            throw new IllegalStateException("user-without-card");
        }
        Card card = c.get();
        if (!card.isActive()) {
            throw new IllegalStateException("card-not-active");
        }
        if (!cardValidationService.isValid(card)) {
            throw new IllegalStateException("card-not-valid");
        }
    }

    public void validateHighFrequency(String userId) {
        LocalDateTime twoMinutesAgo = LocalDateTime.now().minusMinutes(2);
        long count = transactionRepository.countByUserIdAndCreatedAtAfter(userId, twoMinutesAgo);
        if (count >= 3) throw new IllegalStateException("high-frequency-small-interval");
    }

    public void validateNoDuplicate(String userId, BigDecimal amount, String merchant) {
        LocalDateTime twoMinutesAgo = LocalDateTime.now().minusMinutes(2);
        long dup = transactionRepository.countByUserIdAndAmountAndMerchantAndCreatedAtAfter(userId, amount, merchant, twoMinutesAgo);
        if (dup >= 2) throw new IllegalStateException("duplicated-transaction");
    }
}
