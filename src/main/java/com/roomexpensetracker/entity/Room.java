package com.roomexpensetracker.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter 
@Setter
@Table(name="rooms")
public class Room {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long roomId;
	
	@Column(nullable = false)
	private String roomName;
	private String address;
	
	private String joinCode;
	
	private LocalDateTime createdAt = LocalDateTime.now();
	
	@OneToMany(mappedBy = "room", cascade= CascadeType.ALL, fetch = FetchType.EAGER)
	private List<User> users;
	
	@OneToMany(mappedBy = "room", cascade=CascadeType.ALL)
	private List<Month> months;
}
