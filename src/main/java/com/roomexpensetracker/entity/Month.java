package com.roomexpensetracker.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="months", uniqueConstraints=@UniqueConstraint(columnNames= {"month", "year"}))
public class Month {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long monthId;
	
	private int month;
	private int year;
	private boolean isclosed = false;
	
	// getters and Setter
	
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

