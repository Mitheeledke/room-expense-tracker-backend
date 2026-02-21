package com.roomexpensetracker.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.roomexpensetracker.config.SecurityUtil;
import com.roomexpensetracker.dto.PresenceRequestDTO;
import com.roomexpensetracker.dto.PresenceResponseDTO;
import com.roomexpensetracker.entity.Month;
import com.roomexpensetracker.entity.Presence;
import com.roomexpensetracker.entity.User;
import com.roomexpensetracker.mapper.PresenceMapper;
import com.roomexpensetracker.repository.MonthRepository;
import com.roomexpensetracker.repository.PresenceRepository;
import com.roomexpensetracker.service.PresenceService;


@Service
public class PresenceServiceImpl implements PresenceService{
	
	private final PresenceRepository presenceRepo;
	private final SecurityUtil secUtil;
	private final MonthRepository monthRepo;
	
	
	PresenceServiceImpl(PresenceRepository presenceRepo, 
			SecurityUtil secUtil, MonthRepository monthRepo){
		this.presenceRepo = presenceRepo;
		this.monthRepo = monthRepo;
		this.secUtil = secUtil;
	}
	

	@Override
	public PresenceResponseDTO markAbsent(PresenceRequestDTO dto) {
		if(dto.getAbsentFrom().isAfter(dto.getAbsentTo())) {
			throw new RuntimeException("Invalid absence Range..!");
		}
		if(dto.getAbsentFrom().isAfter(LocalDate.now()) && 
				dto.getAbsentTo().isAfter(LocalDate.now())) {
			 throw new RuntimeException("Future Absenece not allowedd,....~");
		}
		
		User user = secUtil.getCurUser();
		
		int monthVal = dto.getAbsentFrom().getMonthValue();
		int yearVal = dto.getAbsentFrom().getYear();
		
		Month month = monthRepo.findByMonthAndYearAndRoom(monthVal, yearVal, user.getRoom())
				.orElseThrow(() -> new RuntimeException("Month Not Found.!"));
		
		if(month.isIsclosed()) {
			throw new RuntimeException("Month as been closed..");
		}
		
		Presence presence = new Presence();
		presence.setAbsentFrom(dto.getAbsentFrom());
		presence.setAbsentTo(dto.getAbsentTo());
		presence.setMonth(month);
		presence.setUser(user);
		
		presenceRepo.save(presence);
		
		return PresenceMapper.toDTO(presence);
	}

	@Override
	public List<PresenceResponseDTO> getPresenceByMonth(LocalDate date) {
		int monthVal = date.getMonthValue();
		int yearVal = date.getYear();
		User user = secUtil.getCurUser();
		
		Month month = monthRepo.findByMonthAndYearAndRoom(monthVal, yearVal, user.getRoom())
				.orElseThrow(() -> new RuntimeException("No month found.."));
		return presenceRepo.findByMonth(month)
				.stream()
				.map(PresenceMapper::toDTO)
				.collect(Collectors.toList());
	}

}
