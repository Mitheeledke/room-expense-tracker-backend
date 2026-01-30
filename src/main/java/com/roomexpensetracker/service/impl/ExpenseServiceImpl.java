package com.roomexpensetracker.service.impl;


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

        Month month = monthRepo.findById(dto.getMonthId())
                .orElseThrow(() -> new RuntimeException("Month not found"));

        Expense expense = ExpenseMapper.toEntity(dto, user, month);
        expenseRepo.save(expense);

        return ExpenseMapper.toDTO(expense);
    }
    @Override
    public List<ExpenseResponseDTO> getExpensesByMonth(Long monthId) {

    	return expenseRepo.findByMonthMonthId(monthId)
                .stream()
                .map(ExpenseMapper::toDTO)
                .toList();
    }
}
