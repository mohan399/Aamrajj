package com.aamraj.mango.customer.entity;

/**
 * Enum for Payment Methods
 */
public enum PaymentMethod {
    CASH_ON_DELIVERY("Cash on Delivery"),
    UPI("UPI Payment"),
    CREDIT_CARD("Credit Card"),
    DEBIT_CARD("Debit Card"),
    NET_BANKING("Net Banking"),
    WALLET("Digital Wallet"),
    EMI("EMI Payment");
    
    private final String description;
    
    PaymentMethod(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}