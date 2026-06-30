package com.streamer.musicstreamer.domain.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.streamer.musicstreamer.domain.model.Transaction;
import com.streamer.musicstreamer.domain.repository.TransactionRepository;

@Service
public class TransactionDomainService implements TransactionServicePort {
    private final TransactionRepository transactionRepository;
    private final AntiFraudService antiFraudService;

    public TransactionDomainService(TransactionRepository transactionRepository, AntiFraudService antiFraudService) {
        this.transactionRepository = transactionRepository;
        this.antiFraudService = antiFraudService;
    }

    @Override
    public Transaction authorizeTransaction(String userId, BigDecimal amount, String merchant) {
        // Validate card presence and validity
        antiFraudService.validateCard(userId);

        // Fraud checks
        antiFraudService.validateHighFrequency(userId);
        antiFraudService.validateNoDuplicate(userId, amount, merchant);

        Transaction tx = new Transaction(userId, amount, merchant, "APPROVED");
        return transactionRepository.save(tx);
    }
}
