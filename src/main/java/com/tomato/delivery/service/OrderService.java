
package com.tomato.delivery.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tomato.delivery.dto.CreateOrderRequest;
import com.tomato.delivery.entity.FoodOrder;
import com.tomato.delivery.entity.OrderStatus;
import com.tomato.delivery.entity.Role;
import com.tomato.delivery.entity.User;
import com.tomato.delivery.repository.FoodOrderRepository;
import com.tomato.delivery.repository.UserRepository;

@Service
public class OrderService {

    private final FoodOrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(
            FoodOrderRepository orderRepository,
            UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public FoodOrder createOrder(
            String customerEmail,
            CreateOrderRequest request,
            String idempotencyKey) {

        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key header is required");
        }

        // Check whether this request was already processed
        var existingOrder = orderRepository.findByIdempotencyKey(idempotencyKey);

        if (existingOrder.isPresent()) {
            return existingOrder.get();
        }

        // Find authenticated customer
        User customer = userRepository.findByEmail(customerEmail)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        if (customer.getRole() != Role.CUSTOMER) {
            throw new IllegalArgumentException("Only customers can place orders");
        }

        // Find restaurant
        User restaurant = userRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));

        if (restaurant.getRole() != Role.RESTAURANT) {
            throw new IllegalArgumentException("Invalid restaurant ID");
        }

        // Create order
        FoodOrder order = new FoodOrder();

        order.setCustomer(customer);
        order.setRestaurant(restaurant);
        order.setTotal(request.getTotal());
        order.setStatus(OrderStatus.PLACED);
        order.setIdempotencyKey(idempotencyKey);

        return orderRepository.save(order);
    }


@Transactional(readOnly = true)
public FoodOrder getOrder(UUID orderId, String userEmail) {

    FoodOrder order = orderRepository.findById(orderId)
            .orElseThrow(() ->
                    new IllegalArgumentException("Order not found"));

    User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() ->
                    new IllegalArgumentException("User not found"));

    // Admin can access all orders
    if (user.getRole() == Role.ADMIN) {
        return order;
    }

    // Customer can access only their own orders
    if (user.getRole() == Role.CUSTOMER
            && order.getCustomer().getId().equals(user.getId())) {
        return order;
    }

    // Restaurant can access orders assigned to it
    if (user.getRole() == Role.RESTAURANT
            && order.getRestaurant().getId().equals(user.getId())) {
        return order;
    }

    throw new org.springframework.security.access.AccessDeniedException(
            "You are not allowed to access this order");
}


}
