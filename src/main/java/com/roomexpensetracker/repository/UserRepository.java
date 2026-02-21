package com.roomexpensetracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.*;

public interface UserRepository extends JpaRepository<User,Long>{
	
	Optional<User> findByName(String name);
	
	List<User> findByRoom(Room room);

	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);


}
