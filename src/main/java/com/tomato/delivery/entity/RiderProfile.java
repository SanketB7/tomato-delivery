package com.tomato.delivery.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "rider_profiles")
public class RiderProfile {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	private User user;
	
	@Column(nullable = false)
	private double latitude;
	
	@Column(nullable = false)
	private double longitude;
	
	@Column(nullable = false)
	private int capacity;
	
	@Column(nullable = false)
	private LocalDateTime lastLocationAt;

	public RiderProfile() {
		
	}

	public RiderProfile(User user, double latitude, double longitude, int capacity) {
		
		this.user = user;
		this.latitude = latitude;
		this.longitude = longitude;
		this.capacity = capacity;
		this.lastLocationAt = LocalDateTime.now();
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public LocalDateTime getLastLocationAt() {
		return lastLocationAt;
	}

	public void setLastLocationAt(LocalDateTime lastLocationAt) {
		this.lastLocationAt = lastLocationAt;
	}

	public Long getId() {
		return id;
	}
	
	
	
	
	
	
	

}
