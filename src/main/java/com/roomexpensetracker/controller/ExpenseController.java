package com.roomexpensetracker.controller;

import com.roomexpensetracker.dto.*;
import com.roomexpensetracker.service.ExpenseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin
public class ExpenseController {
	
	
	@Autowired
    ExpenseService expenseService;

    @PostMapping
    public ExpenseResponseDTO addExpense(
            @RequestBody ExpenseRequestDTO dto
    ) {
        return expenseService.addExpense(dto);
    }

    @GetMapping("/month")
    public List<ExpenseResponseDTO> getExpensesByMonth(
    		@RequestParam LocalDate date
    ) {
        return expenseService.getExpensesByMonth(date);
    }
}
