package com.financial.calculator.service;

import com.financial.calculator.model.LoanRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LoanServiceTest {

    @Autowired
    private LoanService loanService;

    @MockitoBean
    private CacheManager cacheManager;

    @Test
    void testMonthlyPaymentCalculation() {
        LoanRequest request = new LoanRequest();
        request.setPrincipal(100000);
        request.setAnnualRate(6);
        request.setYears(30);
        double payment = loanService.calculateMonthlyPayment(request);
        assertTrue(payment > 500 && payment < 700);
    }
}
