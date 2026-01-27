package com.roomexpensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roomexpensetracker.entity.Presence;

public interface PresenceRepository extends JpaRepository<Presence, Long>{

}
