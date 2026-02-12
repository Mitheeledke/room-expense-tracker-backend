package com.roomexpensetracker.service.impl;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.roomexpensetracker.dto.MonthResponseDTO;
import com.roomexpensetracker.entity.Month;
import com.roomexpensetracker.mapper.MonthMapper;
import com.roomexpensetracker.repository.MonthRepository;
import com.roomexpensetracker.service.MonthService;
import com.roomexpensetracker.service.SettlementService;

@Service
public class MonthServiceImpl implements MonthService{
	
	
	private final MonthRepository monthRepo;
	private final SettlementService settlementService;
	
	MonthServiceImpl(MonthRepository repo, SettlementService settlementService){
		this.monthRepo = repo;
		this.settlementService = settlementService;
	}
	
	@Override
	public MonthResponseDTO getOrCreateCurrMonth() {
		LocalDate now = LocalDate.now();
		int monthValue = now.getMonthValue();
		int yearValue = now.getYear();
		
		Month month = monthRepo
		        .findByMonthAndYear(monthValue, yearValue)
		        .orElseGet(() -> {
		            Month newMonth = new Month();
		            newMonth.setMonth(monthValue);
		            newMonth.setYear(yearValue);
		            return monthRepo.save(newMonth);
		        });
		return MonthMapper.toDTO(month);
	}
	
	@Override
	public void closeMonth(LocalDate date) {
		int monthVal = date.getMonthValue();
		int yearVal = date.getYear();
		Month month = monthRepo.findByMonthAndYear(monthVal, yearVal)
				.orElseThrow(() ->  new RuntimeException("Month not found..!"));
		if(month.isIsclosed()) throw new RuntimeException("Month already Closed..!");
		
		if(!settlementService.persistSettlement(date)) {
			throw new RuntimeException("Failed to save in Data base...!");
		}
		
		month.setIsclosed(true);
		monthRepo.save(month);
	}
	
}
