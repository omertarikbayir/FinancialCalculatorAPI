package com.financial.calculator.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvestmentServiceTest {

    private final InvestmentService service = new InvestmentService();

    @Test
    void shouldProjectFutureValue() {
        double result = service.projectFutureValue(1000, 5, 10);
        assertTrue(result > 1600);
    }
}
