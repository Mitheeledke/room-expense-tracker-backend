package com.roomexpensetracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.roomexpensetracker.dto.PresenceRequestDTO;
import com.roomexpensetracker.dto.PresenceResponseDTO;


@Service
public interface PresenceService {
	
	PresenceResponseDTO markAbsent(PresenceRequestDTO dto);
	
	List<PresenceResponseDTO> getPresenceByMonth(LocalDate date);

}
