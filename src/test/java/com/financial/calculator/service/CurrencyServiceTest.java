package com.financial.calculator.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CurrencyServiceTest {

    private final CurrencyService service = new CurrencyService();

    @Test
    void shouldConvertCorrectly() {
        // Note: This test now hits live API. In real projects we would mock WebClient.
        double result = service.convert(100, "USD", "EUR");
        assertTrue(result > 0);
    }
}
