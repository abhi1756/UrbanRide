package com.urbanride.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class FareResponse {
    private BigDecimal estimatedFare;
    private String currency = "USD"; // Or your desired currency
    private Double distance; // in kilometers

    public FareResponse(BigDecimal estimatedFare, Double distance) {
        this.estimatedFare = estimatedFare;
        this.distance = distance;
    }
} 