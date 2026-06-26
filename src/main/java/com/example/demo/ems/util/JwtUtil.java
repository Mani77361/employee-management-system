package com.example.demo.ems.util;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final String SECRET = "mysecretkeymysecretkeymysecretkey";
	
	private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
	
	/**
	 * @param username
	 * @return
	 */
	public String generateToken(String username, String role ) {
		return Jwts.builder()
					.setSubject(username)
					.claim("role",role)
					.setIssuedAt(new Date())
					.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
					.signWith(key)
					.compact();
		
	}
	
	public String extractRole(String token) {
		
		return Jwts.parserBuilder()
					.setSigningKey(key)
					.build()
					.parseClaimsJws(token)
					.getBody()
					.get("role" ,String.class);
	}
	public boolean validateToken(String token,String username) {
		
		return extractRole(token).equals(username);
	}
}
