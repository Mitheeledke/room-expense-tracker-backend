package com.roomexpensetracker.config;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.roomexpensetracker.entity.User;


@Component
public class SecurityUtil {
	
	public User getCurUser() {
		Authentication authentication = 
				SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails)) {
		    throw new RuntimeException("User not authenticated");
		}
		
		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
		return userDetails.getUser();
	}
}
