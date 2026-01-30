package com.roomexpensetracker.mapper;

import com.roomexpensetracker.dto.ExpenseRequestDTO;
import com.roomexpensetracker.dto.ExpenseResponseDTO;
import com.roomexpensetracker.entity.*;

public class ExpenseMapper {
	
	public static Expense toEntity(ExpenseRequestDTO dto, User user, Month month) {
		Expense expense = new Expense();
		expense.setAmount(dto.getAmount());
		expense.setType(ExpenseType.valueOf(dto.getExpenseType()));
        expense.setCategory(dto.getCategory());
        expense.setExpenseDate(dto.getExpenseDate());
        expense.setPaidBy(user);
        expense.setMonth(month);
        return expense;
	}
	public static ExpenseResponseDTO toDTO(Expense expense) {
        ExpenseResponseDTO dto = new ExpenseResponseDTO();
        dto.setExpenseId(expense.getExpenseId());
        dto.setAmount(expense.getAmount());
        dto.setExpenseType(expense.getType().name());
        dto.setCategory(expense.getCategory());
        dto.setExpenseDate(expense.getExpenseDate());
        if (expense.getPaidBy() != null) {
            dto.setPaidBy(expense.getPaidBy().getName());
        }
        
        if (expense.getMonth() != null) {
            dto.setMonth(expense.getMonth().getMonth());
            dto.setYear(expense.getMonth().getYear());
        }
        return dto;
    }

}
