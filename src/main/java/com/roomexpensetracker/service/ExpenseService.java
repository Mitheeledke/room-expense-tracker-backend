package com.roomexpensetracker.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.roomexpensetracker.dto.ExpenseRequestDTO;
import com.roomexpensetracker.dto.ExpenseResponseDTO;

public interface ExpenseService {
	ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDTO);
	List<ExpenseResponseDTO> getExpensesByMonth(LocalDate date);
}
