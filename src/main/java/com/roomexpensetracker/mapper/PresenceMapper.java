package com.roomexpensetracker.mapper;

import com.roomexpensetracker.dto.PresenceResponseDTO;
import com.roomexpensetracker.entity.Presence;

public class PresenceMapper {
	
	public static PresenceResponseDTO toDTO(Presence p) {
		PresenceResponseDTO dto = new PresenceResponseDTO();
		dto.setPresenceId(p.getPresenceId());
		dto.setAbsentFrom(p.getAbsentFrom());
		dto.setAbsentTo(p.getAbsentTo());
		dto.setUserName(p.getUser().getName());
		return dto;
	}
}
