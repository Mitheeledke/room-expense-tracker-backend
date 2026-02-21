package com.roomexpensetracker.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JoinRoomRequestDTO {
	
	private String joinCode;
	private String name;
	private String email;
	private String password;

}
