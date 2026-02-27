package com.example.valuation_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/valuation")
public class ValuationController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @PostMapping("/publish/{carId}/{valuationId}")
    public String publishValuation(@PathVariable String valuationId, @PathVariable String carId) {
        // Placeholder for actual valuation logic
        kafkaTemplate.send("ValuationTopic",
                "Valuation completed for asset " + carId + " with valuation ID " + valuationId);

        return "Valuation data published to Kafka topic";
    }

    @PostMapping("/publishWithKey")
    public String publishValuationWithKey(@RequestParam String carId, @RequestParam String valuationId) {
        // Placeholder for actual valuation logic
        kafkaTemplate.send("valuationTopicWithKey", carId,
                "Valuation completed for asset " + carId + " with valuation ID " + valuationId);

        return "Valuation data published to Kafka topic";
    }

}
