package com.roomexpensetracker.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.roomexpensetracker.config.JwtUtil;
import com.roomexpensetracker.dto.CreateRoomRequestDTO;
import com.roomexpensetracker.dto.JoinRoomRequestDTO;
import com.roomexpensetracker.dto.LoginResponseDTO;
import com.roomexpensetracker.entity.Room;
import com.roomexpensetracker.entity.User;
import com.roomexpensetracker.repository.RoomRepository;
import com.roomexpensetracker.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {
	
	private final UserRepository userRepo;
	private final JwtUtil jutil;
	private final PasswordEncoder passwordEncoder;
	private final RoomRepository roomRepo;
	
	public AuthController(UserRepository userRepo,
			JwtUtil jutil, PasswordEncoder passwordEncoder, RoomRepository roomRepo) {
		this.userRepo = userRepo;
		this.jutil = jutil;
		this.passwordEncoder = passwordEncoder;
		this.roomRepo = roomRepo;
	}
	
	
	@PostMapping("/create-room")
	@Transactional
	public Map<String, String> createRoom(@RequestBody CreateRoomRequestDTO request){
		
		if(userRepo.existsByEmail(request.getEmail())) {
			throw new RuntimeException("User already exist with this emailId");
		}
		
		Room room = new Room();
		room.setAddress(request.getAddress());
		room.setRoomName(request.getRoomName());
		room.setJoinCode(UUID.randomUUID().toString().substring(0,8));
		roomRepo.save(room);
		
		
		
		User user = new User();
		user.setEmail(request.getEmail());
		user.setName(request.getName());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRoom(room);
		userRepo.save(user);
		
		String token = jutil.generateToken(request.getEmail());
		
		return Map.of(
				"token",token,
				"joinCode", room.getJoinCode());
				
	}
	
	@PostMapping("/user-register")
	@Transactional
	public Map<String, String> userRegister(@RequestBody JoinRoomRequestDTO req){
		
		Room room = roomRepo.findByJoinCode(req.getJoinCode())
				.orElseThrow(() -> new RuntimeException("No Room Found with this Join Code"));
		User user = new User();
		
		if(userRepo.existsByEmail(req.getEmail())) {
			throw new RuntimeException("User already exist with this emailId");
		}
		
		user.setEmail(req.getEmail());
		user.setRoom(room);
		user.setName(req.getName());
		user.setPassword(passwordEncoder.encode(req.getPassword()));
		
		userRepo.save(user);
		
		String token = jutil.generateToken(user.getEmail());
		
		return Map.of(
				"token",token);
				
	}
	
	
	@PostMapping("/login")
	public Map<String, String> login(@RequestBody LoginResponseDTO req){
		User user = userRepo.findByEmail(req.getEmail())
				.orElseThrow(() -> new RuntimeException("No email verified user found"));
		if(!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
			throw new RuntimeException("Password Mismatch..!");
		}
		
		String token = jutil.generateToken(user.getEmail());
		
		return Map.of("token", token);
	}
	
	
}
