package com.example.notification_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener(topics = "ValuationTopic", groupId = "notification-group")
    public void consumeValuationMessage(String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        // Placeholder for actual notification logic
        System.out.println("Notification received message: " + message);
        System.out.println("Partition: " + partition + ", Offset: " + offset);
    }
}
