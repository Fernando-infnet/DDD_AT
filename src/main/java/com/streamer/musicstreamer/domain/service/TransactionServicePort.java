package com.streamer.musicstreamer.domain.service;

import java.math.BigDecimal;

import com.streamer.musicstreamer.domain.model.Transaction;

public interface TransactionServicePort {
    Transaction authorizeTransaction(String userId, BigDecimal amount, String merchant);
}
