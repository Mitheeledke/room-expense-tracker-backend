package com.roomexpensetracker.mapper;

import com.roomexpensetracker.dto.SettlementResponseDTO;
import com.roomexpensetracker.entity.Settlement;

public class SettlementMapper {
	
	public static SettlementResponseDTO toDTO(Settlement settlement) {
		SettlementResponseDTO dto = new SettlementResponseDTO();
		
		dto.setFixedShare(settlement.getFixedShare());
		dto.setVariableAmount(settlement.getVariableShare());
		dto.setPaidAmount(settlement.getPaidAmount());
		dto.setTotalShare(settlement.getTotalShare());
		dto.setUserName(settlement.getUser().getName());
		dto.setNetBalance(settlement.getNetBalance());
		
		return dto;
	}

}
