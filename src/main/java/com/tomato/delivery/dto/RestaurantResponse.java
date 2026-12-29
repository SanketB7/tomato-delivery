package com.tomato.delivery.dto;

import java.util.UUID;

import com.tomato.delivery.entity.Restaurant;

public class RestaurantResponse {

	private UUID id;
	private String name;
	private String description;
	private String address;
	private String cuisine;
	private String imageUrl;
	private Double rating;
	private boolean active;
	public RestaurantResponse(Restaurant restaurant) {
		super();
		this.id = restaurant.getId();
		this.name = restaurant.getName();
		this.description = restaurant.getDescription();
		this.address = restaurant.getAddress();
		this.cuisine = restaurant.getCuisine();
		this.imageUrl = restaurant.getImageUrl();
		this.rating = restaurant.getRating();
		this.active = restaurant.isActive();
	}
	public UUID getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDescription() {
		return description;
	}
	public String getAddress() {
		return address;
	}
	public String getCuisine() {
		return cuisine;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public Double getRating() {
		return rating;
	}
	public boolean isActive() {
		return active;
	}
	
	
	
}
