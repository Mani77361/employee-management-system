	package com.example.demo.ems.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.ems.entity.AppUser;
import com.example.demo.ems.repository.UserRepository;
import com.example.demo.ems.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
	
	private final JwtUtil jwtUtil;
	
	private final UserRepository repository;
	
	@PostMapping("/login")
	public String login(@RequestParam String username,
						@RequestParam String password) {
		
		AppUser user= repository.findByUsername(username)
										.orElseThrow(
												()-> new RuntimeException("User Not Found"));
		
		if (!user.getPassword().equals(password)) {
			
			throw new RuntimeException("Invalid Credentioal");
		}
			return jwtUtil.generateToken(username , user.getRole().name());
		}

}


	