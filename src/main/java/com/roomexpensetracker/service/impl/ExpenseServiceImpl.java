package com.roomexpensetracker.service.impl;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.roomexpensetracker.dto.ExpenseRequestDTO;
import com.roomexpensetracker.dto.ExpenseResponseDTO;
import com.roomexpensetracker.entity.*;
import com.roomexpensetracker.mapper.ExpenseMapper;
import com.roomexpensetracker.repository.ExpenseRepository;
import com.roomexpensetracker.repository.MonthRepository;
import com.roomexpensetracker.repository.UserRepository;
import com.roomexpensetracker.service.ExpenseService;

@Service
public class ExpenseServiceImpl implements ExpenseService {
	
	private final ExpenseRepository expenseRepo;
    private final UserRepository userRepo;
    private final MonthRepository monthRepo;

    public ExpenseServiceImpl( ExpenseRepository expenseRepo, UserRepository userRepo,
    		MonthRepository monthRepo) {
        this.expenseRepo = expenseRepo;
        this.userRepo = userRepo;
        this.monthRepo = monthRepo;
    }
    
    @Override
    public ExpenseResponseDTO addExpense(ExpenseRequestDTO dto) {

        User user = userRepo.findById(dto.getPaidByUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        LocalDate expenseDate = dto.getExpenseDate();
        
        if (expenseDate.isAfter(LocalDate.now())) {
            throw new RuntimeException("Future expenses are not allowed");
        }

        int monthValue = expenseDate.getMonthValue();
        int yearValue = expenseDate.getYear();

        Month month = monthRepo
                .findByMonthAndYear(monthValue, yearValue)
                .orElseGet(() -> {
                    Month newMonth = new Month();
                    newMonth.setMonth(monthValue);
                    newMonth.setYear(yearValue);
                    return monthRepo.save(newMonth);
                });
        if (month.isIsclosed()) {
            throw new RuntimeException("Cannot add expense to a closed month");
        }

        Expense expense = ExpenseMapper.toEntity(dto, user, month);
        expenseRepo.save(expense);

        return ExpenseMapper.toDTO(expense);
    }

	@Override
	public List<ExpenseResponseDTO> getExpensesByMonth(LocalDate date) {
		Month month = monthRepo.findByMonthAndYear(date.getMonthValue(), date.getYear())
	            .orElseThrow(() -> new RuntimeException("Month record not initialized"));

	    return expenseRepo.findByMonthMonthId(month.getMonthId())
	            .stream()
	            .map(ExpenseMapper::toDTO)
	            .toList();
	}
}
