package com.bank.multicurrencybanking.transaction.service;

import com.bank.multicurrencybanking.transaction.dto.event.TransactionEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TransactionHistoryProducerService {
    private static final String TRANSFER_TOPIC = "transaction-history-topic";
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public TransactionHistoryProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendTransferEvent(TransactionEvent event) {
        System.out.println(">>> [이체] Kafka 메시지 발행: " + event);
        this.kafkaTemplate.send(TRANSFER_TOPIC, event);
    }
}