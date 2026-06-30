package com.streamer.musicstreamer.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.streamer.musicstreamer.domain.model.Transaction;
import com.streamer.musicstreamer.domain.service.TransactionServicePort;
import com.streamer.musicstreamer.web.dto.AuthorizeTransactionRequest;
import com.streamer.musicstreamer.web.dto.TransactionResponse;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionServicePort transactionService;

    public TransactionController(TransactionServicePort transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/{userId}/authorize")
    public ResponseEntity<TransactionResponse> authorize(@PathVariable String userId, @Validated @RequestBody AuthorizeTransactionRequest req) {
        Transaction transaction = transactionService.authorizeTransaction(userId, req.getAmount(), req.getMerchant());
        return ResponseEntity.ok(TransactionResponse.from(transaction));
    }
}
