package com.roomexpensetracker.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.*;

public interface UserRepository extends JpaRepository<User,Long>{
	
	Optional<User> findByName(String name);

}
