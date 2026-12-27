package com.tomato.delivery.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class EvalActorsRequest {
	
	@Min(value = 0, message = "Riders cannot be negative")
	@Max(value = 1000, message = "Maximum 1000 riders allowed")
	private int riders;
	
	@Min(value = 0, message = "Restaurants cannot be negative")
	@Max(value = 1000, message = "Maximum 1000 restaurants allowed")
	private int restaurants;
	
	@Min(value = 0, message = "Customers cannot be negative")
	@Max(value = 1000, message = "Maximum 1000 customers allowed")
	private int customers;
	
	@NotNull(message = "Location is required")
	@Valid
	private Near near;
	
	@Min(value = 1, message = "Rider capacity must be at least 1")
	private int rider_capacity = 2;
	
	public static class Near{
		@Min(value = -90, message = "Latitude must be at least -90")
		@Max(value = 90, message = "Latitude cannot exceed 90")
		private double lat;
		
		@Min(value = -180, message = "Longitude must be at least -180")
		@Max(value = 180, message = "Longitude cannot exceed 180")
		private double lng;

		public double getLat() {
			return lat;
		}

		public void setLat(double lat) {
			this.lat = lat;
		}

		public double getLng() {
			return lng;
		}

		public void setLng(double lng) {
			this.lng = lng;
		}
		
		
	}

	public int getRiders() {
		return riders;
	}

	public void setRiders(int riders) {
		this.riders = riders;
	}

	public int getRestaurants() {
		return restaurants;
	}

	public void setRestaurants(int restaurants) {
		this.restaurants = restaurants;
	}

	public int getCustomers() {
		return customers;
	}

	public void setCustomers(int customers) {
		this.customers = customers;
	}

	public Near getNear() {
		return near;
	}

	public void setNear(Near near) {
		this.near = near;
	}

	public int getRider_capacity() {
		return rider_capacity;
	}

	public void setRider_capacity(int rider_capacity) {
		this.rider_capacity = rider_capacity;
	}
	

}
