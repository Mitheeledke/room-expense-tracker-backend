package com.roomexpensetracker.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	private String name;
	
	@Column(unique=true)
	private String email;
	private String password;
	
	private LocalDateTime createdAt = LocalDateTime.now();
	
}
