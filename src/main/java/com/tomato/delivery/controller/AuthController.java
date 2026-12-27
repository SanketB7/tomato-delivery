package com.tomato.delivery.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tomato.delivery.dto.LoginRequest;
import com.tomato.delivery.dto.LoginResponse;
import com.tomato.delivery.service.AuthenticationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthenticationService authenticationService;

	public AuthController(AuthenticationService authenticationService) {
		this.authenticationService = authenticationService;
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
		String token = authenticationService.login(request.getEmail(), request.getPassword());
		
		return ResponseEntity.ok(new LoginResponse(token));
	}
	
	@GetMapping("/me")
	public ResponseEntity<?> getCurrentUser(org.springframework.security.core.Authentication authentication){
		
		return ResponseEntity.ok(
				java.util.Map.of(
						"email", authentication.getName(),
						"roles", authentication.getAuthorities()
						.stream()
						.map(authority -> authority.getAuthority())
						.toList()
						)
				);
	}
	
	@GetMapping("/admin-check")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> adminCheck(){
		return ResponseEntity.ok("Admin access granted");
	}
	
}
