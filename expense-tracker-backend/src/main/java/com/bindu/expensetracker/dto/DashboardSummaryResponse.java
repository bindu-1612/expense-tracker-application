package com.bindu.expensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class DashboardSummaryResponse {

    private BigDecimal totalExpenses;

    private Long totalTransactions;

    private Double  averageExpense;

    private BigDecimal highestExpense;

}