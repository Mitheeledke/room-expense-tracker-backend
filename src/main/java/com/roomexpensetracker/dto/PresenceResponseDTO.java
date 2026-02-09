package com.roomexpensetracker.dto;

import java.time.LocalDate;

public class PresenceResponseDTO {
	
	private long presenceId;
	private String userName;
	private LocalDate absentFrom;
	private LocalDate absentTo;
	
	public long getPresenceId() {
		return presenceId;
	}
	public void setPresenceId(long presenceId) {
		this.presenceId = presenceId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public LocalDate getAbsentFrom() {
		return absentFrom;
	}
	public void setAbsentFrom(LocalDate absentFrom) {
		this.absentFrom = absentFrom;
	}
	public LocalDate getAbsentTo() {
		return absentTo;
	}
	public void setAbsentTo(LocalDate absentTo) {
		this.absentTo = absentTo;
	}
	
	
}
