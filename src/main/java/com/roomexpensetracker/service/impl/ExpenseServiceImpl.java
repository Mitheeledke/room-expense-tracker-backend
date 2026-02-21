package com.roomexpensetracker.service.impl;


import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.roomexpensetracker.config.SecurityUtil;
import com.roomexpensetracker.dto.ExpenseRequestDTO;
import com.roomexpensetracker.dto.ExpenseResponseDTO;
import com.roomexpensetracker.entity.*;
import com.roomexpensetracker.mapper.ExpenseMapper;
import com.roomexpensetracker.repository.ExpenseRepository;
import com.roomexpensetracker.repository.MonthRepository;
import com.roomexpensetracker.repository.RoomRepository;
import com.roomexpensetracker.repository.UserRepository;
import com.roomexpensetracker.service.ExpenseService;

@Service
public class ExpenseServiceImpl implements ExpenseService {
	
	private final ExpenseRepository expenseRepo;
    private final UserRepository userRepo;
    private final MonthRepository monthRepo;
    private final SecurityUtil securityUtil;

    public ExpenseServiceImpl( ExpenseRepository expenseRepo, UserRepository userRepo,
    		MonthRepository monthRepo,RoomRepository roomRepo, SecurityUtil securityUtil) {
        this.expenseRepo = expenseRepo;
        this.userRepo = userRepo;
        this.monthRepo = monthRepo;
        this.securityUtil = securityUtil;
    }
    
    @Override
    public ExpenseResponseDTO addExpense(ExpenseRequestDTO dto) {

        User user = userRepo.findById(dto.getPaidByUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if(user.getRoom().getRoomId() != securityUtil.getCurUser().getRoom().getRoomId()) {
        	throw new RuntimeException("Sorry you cant add other room Expenses as you are not a member");
        }
        
        LocalDate expenseDate = dto.getExpenseDate();
        
        if (expenseDate.isAfter(LocalDate.now())) {
            throw new RuntimeException("Future expenses are not allowed");
        }

        int monthValue = expenseDate.getMonthValue();
        int yearValue = expenseDate.getYear();

        Month month = monthRepo
                .findByMonthAndYearAndRoom(monthValue, yearValue, user.getRoom())
                .orElseGet(() -> {
                    Month newMonth = new Month();
                    newMonth.setMonth(monthValue);
                    newMonth.setYear(yearValue);
                    newMonth.setRoom(user.getRoom());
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
		User user = securityUtil.getCurUser();
		Month month = monthRepo.findByMonthAndYearAndRoom(date.getMonthValue(),
				date.getYear(), user.getRoom())
	            .orElseThrow(() -> new RuntimeException("Month record not initialized"));

	    return expenseRepo.findByMonthMonthId(month.getMonthId())
	            .stream()
	            .map(ExpenseMapper::toDTO)
	            .toList();
	}
	
	
}
