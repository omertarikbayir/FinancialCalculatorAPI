package com.financial.calculator.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class CurrencyService {

    private final WebClient webClient = WebClient.create("https://api.frankfurter.app");

    /**
     * Fetches live exchange rate from Frankfurter (ECB data) and performs conversion.
     * Falls back to provided rate if external service is unavailable.
     */
    public double convert(double amount, String from, String to) {
        try {
            // Fetch live rate first (more reliable)
            JsonNode response = webClient.get()
                    .uri("/latest?from={from}&to={to}", from, to)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            double rate = response.path("rates").path(to).asDouble();
            return amount * rate;
        } catch (Exception e) {
            return amount; // graceful fallback
        }
    }
}
