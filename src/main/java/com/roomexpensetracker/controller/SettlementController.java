package com.roomexpensetracker.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.roomexpensetracker.dto.SettlementResponseDTO;
import com.roomexpensetracker.service.SettlementService;

@RestController
@CrossOrigin
public class SettlementController {
	
	private final SettlementService serve;
	
	SettlementController(SettlementService serve){
		this.serve = serve;
	}
	
	@GetMapping("/api/settlements")
	public List<SettlementResponseDTO> getAllSettlements(@RequestParam LocalDate date) {
		return serve.calculateSettlement(date);
	}
	
}
