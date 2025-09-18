package com.pft.transaction.controller;

import com.pft.transaction.dto.TransactionDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Transaction", description = "CRUD operations for user transactions")
public interface TransactionController {

    @Operation(summary = "Get all transactions for user")
    @GetMapping("/user/{userId}")
    ResponseEntity<List<TransactionDto>> getAllTransactionsByUser(
            @PathVariable UUID userId
    );

    @Operation(summary = "Create a new transaction")
    @PostMapping
    ResponseEntity<TransactionDto> createTransaction(
            @Valid @RequestBody TransactionDto transactionDto
    );

    @Operation(summary = "Get transaction by it's ID")
    @GetMapping("/{transactionId}")
    ResponseEntity<TransactionDto> getTransactionById(
            @PathVariable UUID transactionId
    );

    @Operation(summary = "Delete transaction by ID")
    @DeleteMapping("/{transactionId}")
    ResponseEntity<Void> deleteTransaction(
            @PathVariable UUID transactionId
    );
}
