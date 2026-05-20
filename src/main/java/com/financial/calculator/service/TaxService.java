package com.financial.calculator.service;

import org.springframework.stereotype.Service;

@Service
public class TaxService {

    /**
     * Simple flat-rate tax estimation. Production version would apply progressive
     * brackets and regional rules.
     */
    public double calculateIncomeTax(double income, double rate) {
        return income * rate / 100;
    }
}
