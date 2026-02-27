package com.example.audit_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.stereotype.Service;

@Service
public class AuditConsumer {

    @KafkaListener(topics = "ValuationTopic", groupId = "audit-group")
    public void consumeValuationMessage(String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        // Placeholder for actual audit logic
        System.out.println("Audit received message: " + message);
        System.out.println("Partition: " + partition + ", Offset: " + offset);
    }

    @KafkaListener(topics = "valuationEvent", groupId = "audit-group")
    public void consumeValuationEvent(ValuationEvent event) {
        // Placeholder for actual notification logic
        System.out.println("Audit received event: " + event.toString());
    }
}
