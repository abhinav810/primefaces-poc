package com.poc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class LoanStats {
    private String interestRate;
    private String delinquencyDesc;
    private BigDecimal escrowBalance;
    private Integer activeLoanCount;
    private BigDecimal currUPB;

    // Helper to determine if we should render a value (grouping logic simulation)
    private boolean headerRow;
}