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
	@JoinColumn(name = "month_id")
	private Month month;
	
	

//	public long getExpenseId() {
//		return expenseId;
//	}
//
//	public void setExpenseId(long expenseId) {
//		this.expenseId = expenseId;
//	}
//
//	public BigDecimal getAmount() {
//		return amount;
//	}
//
//	public void setAmount(BigDecimal amount) {
//		this.amount = amount;
//	}
//
//	public ExpenseType getType() {
//		return type;
//	}
//
//	public void setType(ExpenseType type) {
//		this.type = type;
//	}
//
//	public String getCategory() {
//		return category;
//	}
//
//	public void setCategory(String category) {
//		this.category = category;
//	}
//
//	public LocalDate getExpenseDate() {
//		return expenseDate;
//	}
//
//	public void setExpenseDate(LocalDate expenseDate) {
//		this.expenseDate = expenseDate;
//	}
//
//	public User getPaidBy() {
//		return paidBy;
//	}
//
//	public void setPaidBy(User paidBy) {
//		this.paidBy = paidBy;
//	}
//
//	public Month getMonth() {
//		return month;
//	}
//
//	public void setMonth(Month month) {
//		this.month = month;
//	}
//	
	

}
