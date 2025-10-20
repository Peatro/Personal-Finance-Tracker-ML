package com.pft.transaction.event;

import com.pft.transaction.Enum.TransactionCategory;
import com.pft.transaction.Enum.TransactionType;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record TransactionCreatedEvent(
        UUID transactionId,
        UUID userId,
        BigDecimal amount,
        TransactionType type,
        TransactionCategory category,
        LocalDateTime createdAt
) {}

