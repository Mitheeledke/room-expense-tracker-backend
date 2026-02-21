package com.roomexpensetracker.config;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.roomexpensetracker.entity.User;
import com.roomexpensetracker.repository.UserRepository;


@Service
public class CustomUserDetailsService implements UserDetailsService{
	private final UserRepository userRepo;
	
	public CustomUserDetailsService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user = userRepo.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("No User Found"));
		
		return new CustomUserDetails(user);
	}
	
	
	
}
