package com.roomexpensetracker.dto;

import java.math.BigDecimal;

public class SettlementResponseDTO {
	
	private String userName;
	private BigDecimal paidAmount;
	private BigDecimal fixedShare;
	private BigDecimal variableAmount;
	private BigDecimal totalShare;
	private BigDecimal netBalance;
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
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
	public BigDecimal getVariableAmount() {
		return variableAmount;
	}
	public void setVariableAmount(BigDecimal variableAmount) {
		this.variableAmount = variableAmount;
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
