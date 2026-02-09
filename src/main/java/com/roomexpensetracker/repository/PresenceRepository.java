package com.roomexpensetracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.Month;
import com.roomexpensetracker.entity.Presence;

public interface PresenceRepository extends JpaRepository<Presence, Long>{
	
	List<Presence> findByMonth(Month month);

}
