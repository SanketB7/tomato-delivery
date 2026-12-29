package com.tomato.delivery.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tomato.delivery.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, UUID> {
	
	List<Restaurant> findByActiveTrue();
	
	Optional<Restaurant> findByUserId(UUID userId);

	Optional<Restaurant> findByIdAndActiveTrue(UUID id);
}
