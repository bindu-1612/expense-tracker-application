package com.bindu.expensetracker.service;

import com.bindu.expensetracker.dto.CategorySummaryResponse;
import com.bindu.expensetracker.dto.DashboardSummaryResponse;

import java.util.List;

public interface DashboardService {

    DashboardSummaryResponse getDashboardSummary();

    List<CategorySummaryResponse> getCategorySummary();

}