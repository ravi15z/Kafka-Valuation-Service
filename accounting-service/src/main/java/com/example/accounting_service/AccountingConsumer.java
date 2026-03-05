package com.example.accounting_service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.BackOff;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Service
public class AccountingConsumer {

    private static final Logger log = LoggerFactory.getLogger(AccountingConsumer.class);

    // for error handling from Valuation-two-service
    @RetryableTopic(attempts = "4", backOff = @BackOff(delay = 2000))
    @KafkaListener(topics = "ValErrTopic", groupId = "accounting-group")
    public void consumeValErrMessage(
            String message,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.OFFSET) long offset) {

        log.info("Received {} from topic {} offset {}", message, topic, offset);

        if ("Truck15".equals(message)) {
            throw new RuntimeException("From Accounting Service");
        }
    }

    @DltHandler
    public void dltListener(
            String message,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(value = KafkaHeaders.DLT_EXCEPTION_MESSAGE, required = false) String exceptionMessage) {

        System.out.println("DLT received message: " + message);
        System.out.println("From topic: " + topic);
        System.out.println("Reason: " + exceptionMessage);
    }

}
