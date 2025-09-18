package com.pft.transaction.service;

import com.pft.transaction.dto.TransactionDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface TransactionService {

    List<TransactionDto> getAllTransactionsByUser(UUID userId);

    TransactionDto createTransaction(TransactionDto transactionDto);

    TransactionDto getTransaction(UUID transactionId);

    void deleteTransaction(UUID transactionId);
}
