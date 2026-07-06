package com.bindu.expensetracker.controller;

import com.bindu.expensetracker.dto.ApiResponse;
import com.bindu.expensetracker.dto.CategorySummaryResponse;
import com.bindu.expensetracker.dto.DashboardSummaryResponse;
import com.bindu.expensetracker.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="Dashboard",description="Dashboard Analytics APIs")
@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @Operation(summary="Get Dashboard Summary")
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<DashboardSummaryResponse>> getDashboardSummary() {

        DashboardSummaryResponse response = dashboardService.getDashboardSummary();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Dashboard summary fetched successfully",
                        response
                )
        );
    }

    @Operation(summary="Get Category Summary")
    @GetMapping("/category-summary")
    public ResponseEntity<ApiResponse<List<CategorySummaryResponse>>> getCategorySummary() {

        return ResponseEntity.ok(

                new ApiResponse<>(
                        true,
                        "Category summary fetched successfully",
                        dashboardService.getCategorySummary()
                )

        );
    }
}