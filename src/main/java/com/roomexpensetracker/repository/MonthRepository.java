package com.roomexpensetracker.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.roomexpensetracker.entity.Month;
import com.roomexpensetracker.entity.Room;
import com.roomexpensetracker.entity.User;

@Repository
public interface MonthRepository extends JpaRepository<Month, Long> {

	Optional<Month> findByMonthAndYearAndRoom(int monthValue, int yearValue, Room room);
}
