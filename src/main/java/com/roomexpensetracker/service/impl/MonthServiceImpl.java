package com.roomexpensetracker.service.impl;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.roomexpensetracker.config.SecurityUtil;
import com.roomexpensetracker.dto.MonthResponseDTO;
import com.roomexpensetracker.entity.Month;
import com.roomexpensetracker.entity.User;
import com.roomexpensetracker.mapper.MonthMapper;
import com.roomexpensetracker.repository.MonthRepository;
import com.roomexpensetracker.repository.UserRepository;
import com.roomexpensetracker.service.MonthService;
import com.roomexpensetracker.service.SettlementService;

@Service
public class MonthServiceImpl implements MonthService{
	
	
	private final MonthRepository monthRepo;
	private final SettlementService settlementService;
	private final SecurityUtil securityUtil;
	
	MonthServiceImpl(MonthRepository repo, SettlementService settlementService,
			UserRepository userRepo, SecurityUtil securityUtil){
		this.monthRepo = repo;
		this.settlementService = settlementService;
		this.securityUtil = securityUtil;
	}
	
	@Override
	@Transactional
	public MonthResponseDTO getOrCreateCurrMonth() {
		LocalDate now = LocalDate.now();
		int monthValue = now.getMonthValue();
		int yearValue = now.getYear();
		
		User user = securityUtil.getCurUser();
		
		Month month = monthRepo
		        .findByMonthAndYearAndRoom(monthValue, yearValue, user.getRoom())
		        .orElseGet(() -> {
		            Month newMonth = new Month();
		            newMonth.setMonth(monthValue);
		            newMonth.setYear(yearValue);
		            newMonth.setRoom(user.getRoom());
		            return monthRepo.save(newMonth);
		        });
		return MonthMapper.toDTO(month);
	}
	
	@Override
	@Transactional
	public void closeMonth(LocalDate date) {
		settlementService.persistSettlementAndCloseMonth(date);
	}
	
}
