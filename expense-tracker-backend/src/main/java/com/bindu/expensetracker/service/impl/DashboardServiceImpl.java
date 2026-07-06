package com.bindu.expensetracker.service.impl;

import com.bindu.expensetracker.dto.CategorySummaryResponse;
import com.bindu.expensetracker.dto.DashboardSummaryResponse;
import com.bindu.expensetracker.repository.ExpenseRepository;
import com.bindu.expensetracker.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ExpenseRepository expenseRepository;

    @Override
    public DashboardSummaryResponse getDashboardSummary() {

        return new DashboardSummaryResponse(
                expenseRepository.getTotalExpenses(),
                expenseRepository.getTotalTransactions(),
                expenseRepository.getAverageExpense(),
                expenseRepository.getHighestExpense()
        );
    }

    @Override
    public List<CategorySummaryResponse> getCategorySummary() {

        return expenseRepository.getCategorySummary();

    }
}