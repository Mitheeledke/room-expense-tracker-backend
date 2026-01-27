package com.roomexpensetracker.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="expenses")
@Getter
@Setter
public class Expense {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long expenseId;
	
	private BigDecimal amount;
	
	@Enumerated(EnumType.STRING)
	private ExpenseType type;
	
	private String category;
	
	private LocalDate expenseDate;
	
	@ManyToOne
	@JoinColumn(name="paid_by")
	private User paidBy;
	
	@ManyToOne
	private Month month;
	

}
