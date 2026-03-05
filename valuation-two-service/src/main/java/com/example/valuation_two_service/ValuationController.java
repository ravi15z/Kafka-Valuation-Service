package com.example.valuation_two_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/valuation")
public class ValuationController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @PostMapping("/publish/{carId}")
    public String publishValuation(@PathVariable String carId) {
        // Placeholder for actual valuation logic
        kafkaTemplate.send("ValErrTopic", carId, carId);

        return "Valuation data published to Kafka topic";
    }

}
