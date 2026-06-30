package com.streamer.musicstreamer.domain.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.streamer.musicstreamer.domain.model.Card;

@Service
public class CardValidationService {
    public boolean isValid(Card card) {
        return card != null && isExpiryValid(card) && isNumberValid(card.getNumber());
    }

    private boolean isExpiryValid(Card card) {
        LocalDate expiry = card.getExpiry();
        return expiry != null && expiry.isAfter(LocalDate.now());
    }

    private boolean isNumberValid(String number) {
        if (number == null) return false;
        String sanitized = number.replaceAll("\\s+", "");
        if (!sanitized.matches("\\d{13,19}")) return false;

        int sum = 0;
        boolean alternate = false;
        for (int i = sanitized.length() - 1; i >= 0; i--) {
            int n = Character.getNumericValue(sanitized.charAt(i));
            if (alternate) {
                n *= 2;
                if (n > 9) n -= 9;
            }
            sum += n;
            alternate = !alternate;
        }
        return sum % 10 == 0;
    }
}
