package com.roomexpensetracker.controller;



import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.roomexpensetracker.dto.PresenceRequestDTO;
import com.roomexpensetracker.dto.PresenceResponseDTO;
import com.roomexpensetracker.service.PresenceService;

@RestController
@RequestMapping("/api/presence")
@CrossOrigin
public class PresenceController {
	
	private final PresenceService presenceSer;
	
	public PresenceController(PresenceService presenceSer){
		this.presenceSer = presenceSer;
	}
	
	@PostMapping
	public PresenceResponseDTO markAbsence(@RequestBody PresenceRequestDTO dto) {
		return presenceSer.markAbsent(dto);
	}
	
	@GetMapping
	public List<PresenceResponseDTO> getPresences(@RequestParam LocalDate date){
		return presenceSer.getPresenceByMonth(date); 
	}
	
}
