package com.poc.view;

import com.poc.model.LoanStats;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Named
@ViewScoped
public class DashboardView implements Serializable {

    @Getter @Setter
    private LocalDate cutOffDate;

    @Getter @Setter
    private String selectedDataset = "DATACOI3.csv";

    @Getter
    private List<String> availableFields;

    @Getter
    private List<LoanStats> reportData;

    @PostConstruct
    public void init() {
        cutOffDate = LocalDate.of(2024, 7, 31);

        // Populate Left Sidebar Fields
        availableFields = Arrays.asList(
                "As of Date", "Delinquency Status", "Escrow Flag", "Guarantor",
                "Loan Age", "Occupancy", "Original Term", "Program Type",
                "Property Type", "Servicing Fee", "State"
        );

        // Populate Dummy Table Data (Simulating the screenshot hierarchy)
        reportData = new ArrayList<>();

        // Group 1
        reportData.add(new LoanStats("3.00-4.50", "", null, 961, new BigDecimal("363098387.00"), true));
        reportData.add(new LoanStats("", "30 Days+", null, 18, new BigDecimal("5959948.00"), false));
        reportData.add(new LoanStats("", "", new BigDecimal("0.00"), 18, new BigDecimal("5959948.00"), false));
        reportData.add(new LoanStats("", "60 Days+", null, 12, new BigDecimal("4137723.00"), false));
        reportData.add(new LoanStats("", "", new BigDecimal("0.00"), 12, new BigDecimal("4137723.00"), false));
        reportData.add(new LoanStats("", "Current", null, 930, new BigDecimal("352707544.00"), false));
        reportData.add(new LoanStats("", "", new BigDecimal("0.00"), 930, new BigDecimal("352707544.00"), false));
    }

    @Getter
    private List<String> selectedFields = new ArrayList<>();

    public void toggleField(String field) {
        if (selectedFields.contains(field)) {
            selectedFields.remove(field);
        } else {
            selectedFields.add(field);
        }
    }
}