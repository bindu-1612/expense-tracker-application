package com.bindu.expensetracker.repository;

import com.bindu.expensetracker.dto.CategorySummaryResponse;
import com.bindu.expensetracker.entity.Expense;
import com.bindu.expensetracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e")
    BigDecimal getTotalExpenses();

    @Query("SELECT COUNT(e) FROM Expense e")
    Long getTotalTransactions();

    @Query("SELECT COALESCE(AVG(e.amount), 0) FROM Expense e")
    Double getAverageExpense();

    @Query("SELECT COALESCE(MAX(e.amount), 0) FROM Expense e")
    BigDecimal getHighestExpense();

    @Query("""
       SELECT new com.bindu.expensetracker.dto.CategorySummaryResponse(
            e.category,
            SUM(e.amount)
       )
       FROM Expense e
       GROUP BY e.category
       ORDER BY SUM(e.amount) DESC
       """)
    List<CategorySummaryResponse> getCategorySummary();
}