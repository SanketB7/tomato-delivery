
package com.tomato.delivery.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.tomato.delivery.entity.FoodOrder;

public class OrderResponse {

    private UUID id;
    private String status;
    private BigDecimal total;

    public OrderResponse(FoodOrder order) {
        this.id = order.getId();
        this.status = order.getStatus().name();
        this.total = order.getTotal();
    }

    public UUID getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
