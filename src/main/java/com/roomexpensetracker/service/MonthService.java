package com.roomexpensetracker.service;

import java.time.LocalDate;

import com.roomexpensetracker.dto.MonthResponseDTO;

public interface MonthService {
	MonthResponseDTO getOrCreateCurrMonth();
	
	void closeMonth(LocalDate date);
}
