package com.pft.transaction.service.impl;

import com.pft.transaction.dto.TransactionDto;
import com.pft.transaction.model.Transaction;
import com.pft.transaction.repository.TransactionRepository;
import com.pft.transaction.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public List<TransactionDto> getAllTransactionsByUser(UUID userId) {
        return transactionRepository.findAllByUserId(userId)
                .stream()
                .map(TransactionDto::fromEntity)
                .toList();
    }

    public TransactionDto createTransaction(TransactionDto transactionDto) {
        Transaction transaction = transactionDto.toEntity();
        return TransactionDto.fromEntity(transactionRepository.save(transaction));
    }

    public TransactionDto getTransaction(UUID transactionId) {
        return transactionRepository.findById(transactionId)
                .map(TransactionDto::fromEntity)
                .orElseThrow();//<-TODO: добавить исключение из global exception
    }

    public void deleteTransaction(UUID transactionId) {
        transactionRepository.deleteById(transactionId);
    }
}
