package com.roomexpensetracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.roomexpensetracker.dto.CloseMonthRequestDTO;
import com.roomexpensetracker.dto.MonthResponseDTO;
import com.roomexpensetracker.service.MonthService;

@RestController
@RequestMapping("/api/months")
@CrossOrigin
public class MonthController {
	
	@Autowired
	private MonthService ser;
	
	@GetMapping("/current")
	public MonthResponseDTO getcurMonth() {
		return ser.getOrCreateCurrMonth();
	}
	
	@PostMapping("/close")
	public void closeMonth(@RequestBody CloseMonthRequestDTO dto) {
		ser.closeMonth(dto.getDate());
	}
	
}
