package com.financial.calculator.controller;

import com.financial.calculator.model.CalculationResult;
import com.financial.calculator.model.LoanRequest;
import com.financial.calculator.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class FinancialController {

    @Autowired private LoanService loanService;
    @Autowired private CurrencyService currencyService;
    @Autowired private TaxService taxService;
    @Autowired private InvestmentService investmentService;

    @PostMapping("/loan/monthly-payment")
    public CalculationResult monthlyPayment(@Valid @RequestBody LoanRequest request) {
        double value = loanService.calculateMonthlyPayment(request);
        return new CalculationResult("monthly_payment", value);
    }

    @PostMapping("/currency/convert")
    public CalculationResult convertCurrency(@RequestParam double amount,
                                             @RequestParam String from,
                                             @RequestParam String to) {
        double value = currencyService.convert(amount, from, to);
        return new CalculationResult("currency_conversion", value);
    }

    @GetMapping("/tax/income")
    public CalculationResult incomeTax(@RequestParam double income, @RequestParam double rate) {
        double value = taxService.calculateIncomeTax(income, rate);
        return new CalculationResult("income_tax", value);
    }

    @GetMapping("/investment/future-value")
    public CalculationResult futureValue(@RequestParam double principal, @RequestParam double rate, @RequestParam int years) {
        double value = investmentService.projectFutureValue(principal, rate, years);
        return new CalculationResult("future_value", value);
    }
}
