package com.roomexpensetracker.dto;

import java.time.LocalDate;

public class PresenceRequestDTO {
	private long userId;
	private LocalDate  absentFrom;
	private LocalDate absentTo;
	
	
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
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
