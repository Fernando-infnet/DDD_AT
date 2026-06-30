package com.streamer.musicstreamer.domain.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.streamer.musicstreamer.domain.model.Card;
import com.streamer.musicstreamer.domain.repository.CardRepository;
import com.streamer.musicstreamer.domain.repository.TransactionRepository;

@ExtendWith(MockitoExtension.class)
class AntiFraudServiceTest {

    @Mock
    TransactionRepository transactionRepository;

    @Mock
    CardRepository cardRepository;

    @Mock
    CardValidationService cardValidationService;

    @InjectMocks
    AntiFraudService antiFraudService;

    @Test
    void shouldRejectInvalidCard() {
        Card card = new Card("user-1", "4111111111111112", LocalDate.now().plusYears(1));
        when(cardRepository.findByUserIdAndActiveTrue("user-1")).thenReturn(List.of(card));
        when(cardValidationService.isValid(card)).thenReturn(false);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> antiFraudService.validateCard("user-1"));
        assertEquals("card-not-valid", ex.getMessage());
    }

    @Test
    void shouldRejectHighFrequencyTransaction() {
        when(transactionRepository.countByUserIdAndCreatedAtAfter(org.mockito.ArgumentMatchers.eq("user-1"), org.mockito.ArgumentMatchers.any())).thenReturn(3L);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> antiFraudService.validateHighFrequency("user-1"));
        assertEquals("high-frequency-small-interval", ex.getMessage());
    }

    @Test
    void shouldRejectDuplicateTransaction() {
        when(transactionRepository.countByUserIdAndAmountAndMerchantAndCreatedAtAfter(org.mockito.ArgumentMatchers.eq("user-1"), org.mockito.ArgumentMatchers.eq(new BigDecimal("10.00")), org.mockito.ArgumentMatchers.eq("store"), org.mockito.ArgumentMatchers.any()))
                .thenReturn(2L);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> antiFraudService.validateNoDuplicate("user-1", new BigDecimal("10.00"), "store"));
        assertEquals("duplicated-transaction", ex.getMessage());
    }
}
