package com.tomato.delivery.dto;

import java.util.List;

public class EvalActorsResponse {
	
	private List<ActorResponse> riders;
	private List<ActorResponse> restaurants;
	private List<ActorResponse> customers;
	public EvalActorsResponse(List<ActorResponse> riders, List<ActorResponse> restaurants,
			List<ActorResponse> customers) {
		
		this.riders = riders;
		this.restaurants = restaurants;
		this.customers = customers;
	}
	public List<ActorResponse> getRiders() {
		return riders;
	}
	public List<ActorResponse> getRestaurants() {
		return restaurants;
	}
	public List<ActorResponse> getCustomers() {
		return customers;
	}
	
	

}
