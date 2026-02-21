package com.roomexpensetracker.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="settlements",
		uniqueConstraints=@UniqueConstraint(columnNames= {"user_id", "month_id"}))
@Getter
@Setter
public class Settlement {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long settlementId;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	@ManyToOne
	@JoinColumn(name = "month_id")
	private Month month;
	
	private BigDecimal paidAmount;
	private BigDecimal fixedShare;
	private BigDecimal variableShare;
	private BigDecimal totalShare;
	private BigDecimal netBalance;
	
	
	//getters and setters
	public long getSettlementId() {
		return settlementId;
	}
	public void setSettlementId(long settlementId) {
		this.settlementId = settlementId;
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
	public BigDecimal getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(BigDecimal paidAmount) {
		this.paidAmount = paidAmount;
	}
	public BigDecimal getFixedShare() {
		return fixedShare;
	}
	public void setFixedShare(BigDecimal fixedShare) {
		this.fixedShare = fixedShare;
	}
	public BigDecimal getVariableShare() {
		return variableShare;
	}
	public void setVariableShare(BigDecimal variableShare) {
		this.variableShare = variableShare;
	}
	public BigDecimal getTotalShare() {
		return totalShare;
	}
	public void setTotalShare(BigDecimal totalShare) {
		this.totalShare = totalShare;
	}
	public BigDecimal getNetBalance() {
		return netBalance;
	}
	public void setNetBalance(BigDecimal netBalance) {
		this.netBalance = netBalance;
	}
	
	
	
}
