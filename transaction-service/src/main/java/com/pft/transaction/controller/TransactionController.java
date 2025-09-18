package com.pft.transaction.controller;

import com.pft.transaction.dto.TransactionDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions")
public interface TransactionController {

    @GetMapping("/user/{userId}")
    ResponseEntity<List<TransactionDto>> getAllTransactionsByUser(
            @PathVariable UUID userId
    );

    @PostMapping
    ResponseEntity<TransactionDto> createTransaction(
            @Valid @RequestBody TransactionDto transactionDto
    );

    @GetMapping("/{transactionId}")
    ResponseEntity<TransactionDto> getTransactionById(
            @PathVariable UUID transactionId
    );

    @DeleteMapping("/{transactionId}")
    ResponseEntity<Void> deleteTransaction(
            @PathVariable UUID transactionId
    );
}
