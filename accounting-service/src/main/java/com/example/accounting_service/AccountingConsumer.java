package com.example.accounting_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AccountingConsumer {
    @KafkaListener(topics = "ValuationTopic", groupId = "accounting-group")
    public void consumeValuationMessage(String message) {
        // Placeholder for actual accounting logic
        System.out.println("Accounting received message: " + message);
    }
}
