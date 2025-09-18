package com.pft.transaction.dto;

import com.pft.transaction.Enum.TransactionType;
import com.pft.transaction.model.Transaction;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO for {@link com.pft.transaction.model.Transaction}
 */
public record TransactionDto(
        UUID id,
        UUID userId,
        String account,
        BigDecimal amount,
        TransactionType type,
        String description,
        LocalDateTime createdAt
) implements Serializable {

    public static TransactionDto fromEntity(Transaction entity) {
        return new TransactionDto(
                entity.getId(),
                entity.getUserId(),
                entity.getAccount(),
                entity.getAmount(),
                entity.getType(),
                entity.getDescription(),
                entity.getCreatedAt()
        );
    }

    public Transaction toEntity() {
        return Transaction.builder()
                .id(id)
                .userId(userId)
                .account(account)
                .amount(amount)
                .type(type)
                .description(description)
                .createdAt(createdAt != null ? createdAt : LocalDateTime.now())
                .build();
    }
}