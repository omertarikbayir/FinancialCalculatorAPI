package com.financial.calculator.model;

public class CalculationResult {
    private String type;
    private double value;

    public CalculationResult(String type, double value) {
        this.type = type;
        this.value = value;
    }

    public String getType() { return type; }
    public double getValue() { return value; }
}
