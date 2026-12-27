package com.tomato.delivery.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final SecretKey secretKey;
	private final long expiration;
	
	
	public JwtService(@Value ("${jwt.secret}") String secret, @Value("${jwt.expiration}") long expiration) {
		this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
		this.expiration = expiration;
	}
	
	public String generateToken(String email, String role) {
		
		Date now = new Date();
		Date expiryDate = new Date(now.getTime() + expiration);
		
		return Jwts.builder()
				.subject(email)
				.claim("role", role)
				.issuedAt(now)
				.expiration(expiryDate)
				.signWith(secretKey)
				.compact();
	}
	 public String extractEmail(String token) {
	        return extractAllClaims(token).getSubject();
	    }
	
	public String extractRole(String token) {
		return extractAllClaims(token).get("role", String.class);
	}
	
	private Claims extractAllClaims(String token) {
		
		return Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	public boolean isTokenValid(String token, String email) {
		
		String tokenEmail = extractEmail(token);
		
		return tokenEmail.equals(email) && !isTokenExpired(token);
	}
	
	public boolean isTokenExpired(String token) {
		Date expirationDate = extractAllClaims(token)
				.getExpiration();
		
		return expirationDate.before(new Date());
	}
	
	
	
}
