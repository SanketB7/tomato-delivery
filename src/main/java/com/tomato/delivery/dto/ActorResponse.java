package com.tomato.delivery.dto;

import java.util.UUID;

public class ActorResponse {
	
	private UUID id;
	private String token;
	private String role;
	private Integer capacity;
	public ActorResponse(UUID id, String token, String role, Integer capacity) {
		super();
		this.id = id;
		this.token = token;
		this.role = role;
		this.capacity = capacity;
	}
	public UUID getId() {
		return id;
	}
	public String getToken() {
		return token;
	}
	public String getRole() {
		return role;
	}
	public Integer getCapacity() {
		return capacity;
	}
	
	

}
