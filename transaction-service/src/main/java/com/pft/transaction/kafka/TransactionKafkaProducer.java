package com.pft.transaction.kafka;

import com.pft.transaction.event.TransactionCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransactionKafkaProducer {

    private final KafkaTemplate<String, TransactionCreatedEvent> kafkaTemplate;
    private static final String TOPIC = "transactions";

    public void send(TransactionCreatedEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}
