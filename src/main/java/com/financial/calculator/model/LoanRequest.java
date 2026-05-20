package com.financial.calculator.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

public class LoanRequest {

    @Positive(message = "Principal must be greater than zero")
    private double principal;

    @Positive(message = "Annual rate must be positive")
    private double annualRate;

    @Min(value = 1, message = "Loan term must be at least 1 year")
    private int years;

    // getters and setters
    public double getPrincipal() { return principal; }
    public void setPrincipal(double principal) { this.principal = principal; }
    public double getAnnualRate() { return annualRate; }
    public void setAnnualRate(double annualRate) { this.annualRate = annualRate; }
    public int getYears() { return years; }
    public void setYears(int years) { this.years = years; }
}
