package com.streamer.musicstreamer.domain.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streamer.musicstreamer.domain.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    List<Transaction> findByUserIdAndCreatedAtAfter(String userId, LocalDateTime after);
    long countByUserIdAndCreatedAtAfter(String userId, LocalDateTime after);
    long countByUserIdAndAmountAndMerchantAndCreatedAtAfter(String userId, BigDecimal amount, String merchant, LocalDateTime after);
}
