package com.financial.calculator.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financial.calculator.model.LoanRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FinancialController.class)
class FinancialControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnMonthlyPayment() throws Exception {
        LoanRequest request = new LoanRequest();
        request.setPrincipal(100000);
        request.setAnnualRate(6);
        request.setYears(30);

        mockMvc.perform(post("/api/v1/loan/monthly-payment")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("monthly_payment"));
    }
}
