package com.tomato.delivery.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tomato.delivery.dto.RegisterRequest;
import com.tomato.delivery.entity.Role;
import com.tomato.delivery.entity.User;
import com.tomato.delivery.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest request){
		
		User user = userService.registerUser(request.getName(), request.getEmail(), request.getPassword(), Role.CUSTOMER);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(Map.of(
						"message", "User registered successfully",
						"userId", user.getId(),
						"name", user.getName(),
						"email", user.getEmail(),
						"role", user.getRole()
						));
		
	}

}
