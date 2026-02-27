package com.example.valuation_one_service;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    NewTopic Event() {
        return TopicBuilder.name("valuationEvent")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
