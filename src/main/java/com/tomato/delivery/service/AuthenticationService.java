package com.tomato.delivery.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.tomato.delivery.entity.User;
import com.tomato.delivery.exception.InvalidCredentialsException;
import com.tomato.delivery.repository.UserRepository;
import com.tomato.delivery.security.JwtService;

@Service
public class AuthenticationService {
	
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	public AuthenticationService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder,
			JwtService jwtService) {
		
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}
	
	public String login(String email, String password) {
		
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));
		
		if(!passwordEncoder.matches(password, user.getPassword())) {
			throw new InvalidCredentialsException("Invalid email or password");
		}
		
		return jwtService.generateToken(user.getEmail(), user.getRole().name());
		
	}
	
	

}
