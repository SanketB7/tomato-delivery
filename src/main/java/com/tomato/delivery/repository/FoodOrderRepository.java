
package com.tomato.delivery.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tomato.delivery.entity.FoodOrder;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, UUID> {

    Optional<FoodOrder> findByIdempotencyKey(String idempotencyKey);

    boolean existsByIdempotencyKey(String idempotencyKey);
}
