package com.roomexpensetracker.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="presence")
@Getter
@Setter
public class Presence {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long presenceId;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "month_id")
	private Month month;
	
	private LocalDate absentFrom;
	private LocalDate absentTo;
	
	//getters and setter
	public long getPresenceId() {
		return presenceId;
	}
	public void setPresenceId(long presenceId) {
		this.presenceId = presenceId;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Month getMonth() {
		return month;
	}
	public void setMonth(Month month) {
		this.month = month;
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
