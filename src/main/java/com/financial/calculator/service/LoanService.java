package com.financial.calculator.service;

import com.financial.calculator.model.LoanRequest;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class LoanService {

    /**
     * Computes the fixed monthly installment using the standard amortization formula.
     * Result is cached in Redis under the "loanPayments" key to avoid recomputation
     * for identical inputs — a common pattern in financial services where inputs
     * rarely change between calls.
     */
    @Cacheable("loanPayments")
    public double calculateMonthlyPayment(LoanRequest request) {
        double monthlyRate = request.getAnnualRate() / 12 / 100;
        int months = request.getYears() * 12;

        // Zero-rate edge case handled explicitly to prevent division by zero
        if (monthlyRate == 0) return request.getPrincipal() / months;

        return request.getPrincipal() * monthlyRate * Math.pow(1 + monthlyRate, months)
                / (Math.pow(1 + monthlyRate, months) - 1);
    }

    /**
     * Convenience method returning total amount paid over the full term.
     * Delegates to monthly calculation to keep logic DRY.
     */
    public double calculateTotalPayment(LoanRequest request) {
        return calculateMonthlyPayment(request) * request.getYears() * 12;
    }
}
