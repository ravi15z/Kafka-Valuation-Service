package com.example.valuation_service;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    NewTopic valuationTopic() {
        return TopicBuilder.name("ValuationTopic")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic valuationTopicWithKey() {
        return TopicBuilder.name("valuationTopicWithKey")
                .partitions(3)
                .replicas(1)
                .build();
    }

}