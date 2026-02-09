package com.roomexpensetracker.mapper;

import com.roomexpensetracker.dto.MonthResponseDTO;
import com.roomexpensetracker.entity.Month;

public class MonthMapper {
	
	public static MonthResponseDTO toDTO(Month month) {
		MonthResponseDTO monDTO = new MonthResponseDTO();
		monDTO.setMonth(month.getMonth());
		monDTO.setClosed(month.isIsclosed());
		monDTO.setMonthId(month.getMonthId());
		monDTO.setYear(month.getYear());
		return monDTO;
	}

}
