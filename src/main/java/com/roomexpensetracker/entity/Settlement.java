package com.roomexpensetracker.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="settlements",
		uniqueConstraints=@UniqueConstraint(columnNames= {"user_user_id", "month_month_id"}))
@Getter
@Setter
public class Settlement {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long settlementId;
	
	@ManyToOne
	private User user;
	@ManyToOne
	private Month month;
	private BigDecimal paidAmount;
	private BigDecimal fixedShare;
	private BigDecimal variableShare;
	private BigDecimal totalShare;
	private BigDecimal netBalance;
}
