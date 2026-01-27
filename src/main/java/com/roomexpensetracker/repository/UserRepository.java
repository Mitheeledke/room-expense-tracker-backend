package com.roomexpensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.*;

public interface UserRepository extends JpaRepository<User,Long>{

}
