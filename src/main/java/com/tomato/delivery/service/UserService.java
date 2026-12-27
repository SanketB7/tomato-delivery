package com.tomato.delivery.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.tomato.delivery.entity.Role;
import com.tomato.delivery.entity.User;
import com.tomato.delivery.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public User registerUser(String name, String email, String password, Role role) {
		
		if(userRepository.existsByEmail(email)) {
			throw new RuntimeException("Email already registered");
		}
		
		User user = new User();
		
		user.setName(name);
		user.setEmail(email);
		user.setPassword(passwordEncoder.encode(password));
		user.setRole(role);
		
		return userRepository.save(user);
	}
	

}
