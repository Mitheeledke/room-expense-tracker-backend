package com.roomexpensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.Month;

public interface MonthRepository extends JpaRepository<Month, Long> {}
