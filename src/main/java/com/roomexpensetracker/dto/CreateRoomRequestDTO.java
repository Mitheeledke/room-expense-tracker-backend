package com.roomexpensetracker.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRoomRequestDTO {
	
	//of creation of room
	private String roomName;
	private String address;
	
	//to create a first user of this room
	private String name;
	private String email;
	private String password;
	
}

