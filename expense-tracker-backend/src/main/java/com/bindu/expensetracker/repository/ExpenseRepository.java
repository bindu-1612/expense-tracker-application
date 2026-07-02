package com.bindu.expensetracker.repository;

import com.bindu.expensetracker.entity.Expense;
import com.bindu.expensetracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);
}