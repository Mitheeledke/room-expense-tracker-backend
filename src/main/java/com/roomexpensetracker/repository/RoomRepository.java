package com.roomexpensetracker.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.roomexpensetracker.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long>{
	
	Optional<Room> findByRoomId(Long roomId);
	Optional<Room> findByJoinCode(String joinCode);
	
	@Query("SELECT r FROM Room r JOIN FETCH r.users WHERE r.roomId = :id")
    Optional<Room> findByIdWithUsers(@Param("id") Long id);

}
