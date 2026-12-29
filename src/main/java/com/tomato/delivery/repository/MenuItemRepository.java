package com.tomato.delivery.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tomato.delivery.entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, UUID>{
	
	List<MenuItem> findByRestaurantId(UUID restaurantId);
	
	List<MenuItem> findByRestaurantIdAndAvailableTrue(UUID restaurantId);
	
	Optional<MenuItem> findByIdAndRestaurantId(UUID id, UUID restaurantId);

}
