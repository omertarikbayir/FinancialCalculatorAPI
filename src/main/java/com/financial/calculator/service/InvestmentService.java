package com.financial.calculator.service;

import org.springframework.stereotype.Service;

@Service
public class InvestmentService {

    /**
     * Compound growth projection using discrete annual compounding.
     * Assumes constant rate and no additional contributions.
     */
    public double projectFutureValue(double principal, double rate, int years) {
        return principal * Math.pow(1 + rate / 100, years);
    }
}
