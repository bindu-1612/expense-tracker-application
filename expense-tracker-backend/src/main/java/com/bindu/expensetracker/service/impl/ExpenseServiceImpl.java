package com.bindu.expensetracker.service.impl;

import com.bindu.expensetracker.dto.ExpenseRequest;
import com.bindu.expensetracker.dto.ExpenseResponse;
import com.bindu.expensetracker.entity.Expense;
import com.bindu.expensetracker.entity.User;
import com.bindu.expensetracker.exception.ResourceNotFoundException;
import com.bindu.expensetracker.repository.ExpenseRepository;
import com.bindu.expensetracker.repository.UserRepository;
import com.bindu.expensetracker.security.CustomUserDetails;
import com.bindu.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private static final Logger log = LoggerFactory.getLogger(ExpenseServiceImpl.class);

    @Override
    public ExpenseResponse createExpense(ExpenseRequest request) {

        User user = getCurrentUser();
        log.info("Creating expense for user {}", user.getEmail());

        Expense expense = Expense.builder()
                .title(request.getTitle())
                .amount(request.getAmount())
                .category(request.getCategory())
                .expenseDate(request.getExpenseDate())
                .description(request.getDescription())
                .user(user)
                .build();

        Expense savedExpense = expenseRepository.save(expense);

        log.info("Expense {} created successfully", savedExpense.getId());

        return mapToResponse(savedExpense);
    }

    @Override
    public List<ExpenseResponse> getExpensesByUser(Long userId) {

        log.info("Fetching all expenses for user {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return expenseRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ExpenseResponse updateExpense(Long expenseId, ExpenseRequest request) {


        log.info("Updating expense {}", expenseId);
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        User user = getCurrentUser();

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setDescription(request.getDescription());
        expense.setUser(user);

        Expense updatedExpense = expenseRepository.save(expense);
        log.info("Expense {} updated successfully", updatedExpense.getId());

        return mapToResponse(updatedExpense);
    }

    @Override
    public void deleteExpense(Long expenseId) {
        log.info("Deleting expense {}", expenseId);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        log.info("Expense {} deleted successfully", expenseId);

        expenseRepository.delete(expense);
    }

    @Override
    public ExpenseResponse getExpenseById(Long expenseId) {

        log.info("Fetching expense {}", expenseId);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        return mapToResponse(expense);
    }

    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        return userDetails.getUser();
    }

    private ExpenseResponse mapToResponse(Expense expense) {

        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getExpenseDate(),
                expense.getDescription(),
                expense.getUser().getId()
        );
    }
}