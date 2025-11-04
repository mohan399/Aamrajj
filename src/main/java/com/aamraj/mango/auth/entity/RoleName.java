package com.aamraj.mango.auth.entity;

/**
 * Enum for different user roles in the Aamraj Mango Platform
 */
public enum RoleName {
    CUSTOMER("Customer - Can place orders and track deliveries"),
    HUB_ADMIN("Hub Admin - Manages inventory and assigns deliveries"),
    DELIVERY_PARTNER("Delivery Partner - Handles order deliveries"),
    SUPER_ADMIN("Super Admin - Full system access and oversight");
    
    private final String description;
    
    RoleName(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}