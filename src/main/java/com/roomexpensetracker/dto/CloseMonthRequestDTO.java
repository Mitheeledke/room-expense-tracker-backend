package com.roomexpensetracker.dto;

import java.time.LocalDate;

public class CloseMonthRequestDTO {
	
	private LocalDate date;

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}
	
}
