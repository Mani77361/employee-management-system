package com.example.demo.ems.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.ems.util.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter{
		
	private final JwtUtil jwtUtil;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		System.out.println("Authorization Header: " +
		        request.getHeader("Authorization"));

	    System.out.println("================================");
	    System.out.println("URI = " + request.getRequestURI());

			String authHeader = request.getHeader("Authorization");
	  System.out.println("AUTH HEADER = " + authHeader);
	  System.out.println("================================");
	  
	  
			System.out.println("Authorization Header = " + authHeader);
			
			if(authHeader != null && authHeader.startsWith("Bearer ")) {
				String token = authHeader.substring(7);
				
				String username = jwtUtil.extractRole(token);
				
				System.out.println("Username = " + username);
				
				String role = jwtUtil.extractRole(token);
				
				User user= new User(username, "", java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" +role)));
				
				UsernamePasswordAuthenticationToken authentication  = new UsernamePasswordAuthenticationToken(user,
																											null,
																											user.getAuthorities());
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				
				SecurityContextHolder.getContext().setAuthentication(authentication);
				
				
			}
			 filterChain.doFilter(request, response);
		
		
		
		
	}
	
}
