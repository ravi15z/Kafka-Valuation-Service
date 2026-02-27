package com.example.valuation_one_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/valuation")
public class Valuation1Controller {
    @Autowired
    private KafkaTemplate<String, ValuationEvent> kafkaTemplate;

    @PostMapping("/publish")
    public ResponseEntity<ValuationEvent> publishValuation(@RequestBody ValuationEvent event) {

        // Placeholder for actual valuation logic
        kafkaTemplate.send("valuationEvent", event.getCarId(),
                event);

        return ResponseEntity.ok().body(event);
    }
}
