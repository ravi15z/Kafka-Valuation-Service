package com.example.valuation_one_service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValuationEvent {
    private String eventType;
    private String carId;
    private String valuationId;
}
