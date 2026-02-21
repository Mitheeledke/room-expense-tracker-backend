package com.roomexpensetracker.entity;

import jakarta.persistence.*;

@Entity
@Table(name="months", uniqueConstraints=@UniqueConstraint(columnNames = {"month", "year", "room_roomId"}))

public class Month {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long monthId;
	
	private int month;
	private int year;
	private boolean isclosed = false;
	
	@ManyToOne
	@JoinColumn(name = "room_id", nullable = false)
	private Room room;
	
	// getters and Setter
	
	public Room getRoom() {
		return room;
	}
	public void setRoom(Room room) {
		this.room = room;
	}
	public long getMonthId() {
		return monthId;
	}
	public void setMonthId(long monthId) {
		this.monthId = monthId;
	}
	public int getMonth() {
		return month;
	}
	public void setMonth(int month) {
		this.month = month;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public boolean isIsclosed() {
		return isclosed;
	}
	public void setIsclosed(boolean isclosed) {
		this.isclosed = isclosed;
	}
	
	
	
	
}

