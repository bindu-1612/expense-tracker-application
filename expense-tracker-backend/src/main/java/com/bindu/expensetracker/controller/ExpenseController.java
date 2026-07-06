package com.bindu.expensetracker.controller;

import com.bindu.expensetracker.dto.ApiResponse;
import com.bindu.expensetracker.dto.ExpenseRequest;
import com.bindu.expensetracker.dto.ExpenseResponse;
import com.bindu.expensetracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
@Tag(name = "Expenses", description = "Expense Management APIs")
public class ExpenseController {

    private final ExpenseService expenseService;

    @Operation(summary = "Create Expense")
    @PostMapping
    public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(@Valid @RequestBody ExpenseRequest request) {

        ExpenseResponse response = expenseService.createExpense(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(

                        new ApiResponse<>(
                                true,
                                "Expense created successfully",
                                response
                        )

                );
    }

    @Operation(summary = "Get Expense by ID")
    @GetMapping("/user/{userId}")
    public
    ResponseEntity<ApiResponse<List<ExpenseResponse>>> getExpensesByUser(@PathVariable Long userId) {

        List<ExpenseResponse> expenses = expenseService.getExpensesByUser(userId);

        return ResponseEntity.ok(

                new ApiResponse<>(
                        true,
                        "Expenses fetched successfully",
                        expenses
                )

        );
    }

    @Operation(summary = "Update Expense")
    @PutMapping("/{expenseId}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> updateExpense(
            @PathVariable Long expenseId,
            @Valid @RequestBody ExpenseRequest request) {

        ExpenseResponse response = expenseService.updateExpense(expenseId, request);

        return ResponseEntity.ok(

                new ApiResponse<>(
                        true,
                        "Expense fetched successfully",
                        response
                )

        );
    }

    @Operation(summary = "Delete Expense")
    @DeleteMapping("/{expenseId}")
    public
    ResponseEntity<ApiResponse<Object>> deleteExpense(@PathVariable Long expenseId) {

        expenseService.deleteExpense(expenseId);

        return ResponseEntity.ok(

                new ApiResponse<>(
                        true,
                        "Expense deleted successfully",
                        null
                )

        );
    }

    @Operation(summary = "Get Expenses for Logged-in User")
    @GetMapping("/{expenseId}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpenseById(@PathVariable Long expenseId) {

        ExpenseResponse response = expenseService.getExpenseById(expenseId);

        return ResponseEntity.ok(

                new ApiResponse<>(
                        true,
                        "Expense fetched successfully",
                        response
                )

        );
    }
}