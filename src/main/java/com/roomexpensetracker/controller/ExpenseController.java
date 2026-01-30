package com.roomexpensetracker.controller;

import com.roomexpensetracker.dto.*;
import com.roomexpensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ExpenseResponseDTO addExpense(
            @RequestBody ExpenseRequestDTO dto
    ) {
        return expenseService.addExpense(dto);
    }

    @GetMapping("/month/{monthId}")
    public List<ExpenseResponseDTO> getExpensesByMonth(
            @PathVariable Long monthId
    ) {
        return expenseService.getExpensesByMonth(monthId);
    }
}
