package com.roomexpensetracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.roomexpensetracker.dto.SettlementResponseDTO;

@Service
public interface SettlementService {
	
	List<SettlementResponseDTO> calculateSettlement(LocalDate date);

	void persistSettlementAndCloseMonth(LocalDate date);
	

}
