package com.pft.transaction.service.impl;

import com.pft.transaction.dto.TransactionDto;
import com.pft.transaction.event.TransactionCreatedEvent;
import com.pft.transaction.kafka.TransactionKafkaProducer;
import com.pft.transaction.mapper.TransactionMapper;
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
    private final TransactionMapper transactionMapper;
    private final TransactionKafkaProducer kafkaProducer;

    public List<TransactionDto> getAllTransactionsByUser(UUID userId) {
        return transactionRepository.findAllByUserId(userId).stream()
                .map(transactionMapper::toDto)
                .toList();
    }

    public TransactionDto createTransaction(TransactionDto transactionDto) {
        Transaction transaction = transactionDto.toEntity();
        Transaction saved = transactionRepository.save(transaction);

        kafkaProducer.send(buildTransactionCreatedKafkaEvent(saved));

        return TransactionDto.fromEntity(saved);
    }

    public TransactionDto getTransaction(UUID transactionId) {
        return transactionRepository.findById(transactionId)
                .map(transactionMapper::toDto)
                .orElseThrow();//<-TODO: добавить исключение из global exception
    }

    public void deleteTransaction(UUID transactionId) {
        transactionRepository.deleteById(transactionId);
    }

    private TransactionCreatedEvent buildTransactionCreatedKafkaEvent(Transaction saved) {
        return TransactionCreatedEvent.builder()
                .transactionId(saved.getId())
                .userId(saved.getUserId())
                .amount(saved.getAmount())
                .type(saved.getType())
                .category(saved.getCategory())
                .createdAt(saved.getCreatedAt())
                .build();
    }
}
