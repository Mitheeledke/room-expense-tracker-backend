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
	private User user;
	
	@ManyToOne
	private Month month;
	
	private LocalDate absentFrom;
	private LocalDate absentTo;
}
