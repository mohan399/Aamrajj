package com.aamraj.mango.customer.entity;

/**
 * Enum for Order Status
 */
public enum OrderStatus {
    PENDING("Order placed, waiting for confirmation"),
    CONFIRMED("Order confirmed, preparing for dispatch"),
    PACKED("Order packed and ready for pickup"),
    SHIPPED("Order shipped from hub"),
    OUT_FOR_DELIVERY("Order out for delivery"),
    DELIVERED("Order delivered successfully"),
    CANCELLED("Order cancelled"),
    RETURNED("Order returned"),
    REFUNDED("Order refunded");
    
    private final String description;
    
    OrderStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}