package com.mizeTech.resourceChain.model;

import java.time.Instant;
import java.util.Map;

public class ExchangeRateList {
    private Instant timestamp;           // When the rates were obtained
    private Map<String, Double> rates;   // Map from currency code to rate

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public Map<String, Double> getRates() {
        return rates;
    }

    public void setRates(Map<String, Double> rates) {
        this.rates = rates;
    }
}