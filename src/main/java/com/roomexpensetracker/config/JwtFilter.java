package com.roomexpensetracker.config;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{
	
	private JwtUtil jwtUtil;
	private CustomUserDetailsService cusUserDetailsSer;
	
	JwtFilter(JwtUtil jwtUtil, CustomUserDetailsService cusUserDetailsSer){
		this.jwtUtil = jwtUtil;
		this.cusUserDetailsSer = cusUserDetailsSer;
	}
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub	
		
		String authHeader = request.getHeader("Authorization");
		System.out.println("Header received: " + authHeader);
		if(authHeader != null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);
			if(jwtUtil.validateToken(token)) {
				System.out.println("Token is Valid!");
				String email = jwtUtil.extractEmail(token);
				CustomUserDetails  userDetails = (CustomUserDetails)cusUserDetailsSer.loadUserByUsername(email);
				UsernamePasswordAuthenticationToken authentication = 
						new UsernamePasswordAuthenticationToken(userDetails
								,null
								, userDetails.getAuthorities());
				SecurityContextHolder.getContext().setAuthentication(authentication);
			}
			else System.out.println("Token Validation failed");
		}
		
		filterChain.doFilter(request, response);
		
	}
	
	
	

}
