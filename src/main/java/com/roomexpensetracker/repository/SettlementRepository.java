package com.roomexpensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.Month;
import com.roomexpensetracker.entity.Settlement;

public interface SettlementRepository extends JpaRepository<Settlement, Long>{
	
	void deleteByMonth(Month month);

}
