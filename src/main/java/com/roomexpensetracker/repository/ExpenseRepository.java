package com.roomexpensetracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
	
	List<Expense> findByMonthMonthId(Long monthId);
}
