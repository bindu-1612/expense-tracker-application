package com.bindu.expensetracker.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Amount is required")
    @Positive(message="Amount must be greater than zero")
    private BigDecimal amount;

    @NotBlank
    @Size(max=50)
    private String category;

    @NotNull(message = "Expense date is required")
    private LocalDate expenseDate;

    @Size(max=255)
    private String description;


}