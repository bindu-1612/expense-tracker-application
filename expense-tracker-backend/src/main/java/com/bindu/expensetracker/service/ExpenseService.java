package com.bindu.expensetracker.service;

import com.bindu.expensetracker.dto.ExpenseRequest;
import com.bindu.expensetracker.dto.ExpenseResponse;

import java.util.List;

public interface ExpenseService {

    ExpenseResponse createExpense(ExpenseRequest request);
    List<ExpenseResponse> getExpensesByUser(Long userId);
    ExpenseResponse updateExpense(Long expenseId, ExpenseRequest request);

    void deleteExpense(Long expenseId);
    ExpenseResponse getExpenseById(Long expenseId);
}