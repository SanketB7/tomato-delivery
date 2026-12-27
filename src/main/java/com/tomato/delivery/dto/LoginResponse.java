package com.tomato.delivery.dto;

public class LoginResponse {

	private String message;
	private String token;
	private String tokenType;
	
	public LoginResponse(String token) {
		this.message = "Login successfull";
		this.token = token;
		this.tokenType = "Bearer";
		
	}

	public String getMessage() {
		return message;
	}

	public String getToken() {
		return token;
	}

	public String getTokenType() {
		return tokenType;
	}
	
	
	
}
