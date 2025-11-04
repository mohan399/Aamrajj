package com.aamraj.mango.customer.entity;

/**
 * Enum for Payment Status
 */
public enum PaymentStatus {
    PENDING("Payment pending"),
    PROCESSING("Payment being processed"),
    COMPLETED("Payment completed successfully"),
    FAILED("Payment failed"),
    CANCELLED("Payment cancelled"),
    REFUNDED("Payment refunded"),
    PARTIAL_REFUND("Partial refund processed");
    
    private final String description;
    
    PaymentStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}