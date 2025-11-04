package Aamraj.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Order number is required")
    @Size(max = 50, message = "Order number must not exceed 50 characters")
    @Column(unique = true, nullable = false, length = 50)
    private String orderNumber;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hub_id")
    private Hub assignedHub;
    
    @NotNull(message = "Order status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private OrderStatus status = OrderStatus.PENDING;
    
    @NotNull(message = "Payment status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;
    
    @NotNull(message = "Delivery type is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private DeliveryType deliveryType = DeliveryType.HOME_DELIVERY;
    
    @NotNull(message = "Subtotal is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Subtotal must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Subtotal must have maximum 10 integer digits and 2 decimal places")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;
    
    @DecimalMin(value = "0.0", message = "Tax amount must be non-negative")
    @Digits(integer = 8, fraction = 2, message = "Tax amount must have maximum 8 integer digits and 2 decimal places")
    @Column(precision = 10, scale = 2)
    @Builder.Default
    private BigDecimal taxAmount = BigDecimal.ZERO;
    
    @DecimalMin(value = "0.0", message = "Delivery charges must be non-negative")
    @Digits(integer = 8, fraction = 2, message = "Delivery charges must have maximum 8 integer digits and 2 decimal places")
    @Column(precision = 10, scale = 2)
    @Builder.Default
    private BigDecimal deliveryCharges = BigDecimal.ZERO;
    
    @DecimalMin(value = "0.0", message = "Discount amount must be non-negative")
    @Digits(integer = 8, fraction = 2, message = "Discount amount must have maximum 8 integer digits and 2 decimal places")
    @Column(precision = 10, scale = 2)
    @Builder.Default
    private BigDecimal discountAmount = BigDecimal.ZERO;
    
    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total amount must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Total amount must have maximum 10 integer digits and 2 decimal places")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;
    
    @Column
    private LocalDateTime orderDate;
    
    @Column
    private LocalDateTime expectedDeliveryDate;
    
    @Column
    private LocalDateTime actualDeliveryDate;
    
    @Column
    private LocalDateTime cancelledAt;
    
    @Size(max = 500, message = "Delivery instructions must not exceed 500 characters")
    @Column(length = 500)
    private String deliveryInstructions;
    
    @Size(max = 500, message = "Cancellation reason must not exceed 500 characters")
    @Column(length = 500)
    private String cancellationReason;
    
    @Size(max = 500, message = "Notes must not exceed 500 characters")
    @Column(length = 500)
    private String notes;
    
    // Delivery Address
    @NotBlank(message = "Delivery address line 1 is required")
    @Size(max = 200, message = "Delivery address line 1 must not exceed 200 characters")
    @Column(nullable = false, length = 200)
    private String deliveryAddressLine1;
    
    @Size(max = 200, message = "Delivery address line 2 must not exceed 200 characters")
    @Column(length = 200)
    private String deliveryAddressLine2;
    
    @NotBlank(message = "Delivery city is required")
    @Size(max = 100, message = "Delivery city must not exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String deliveryCity;
    
    @NotBlank(message = "Delivery state is required")
    @Size(max = 100, message = "Delivery state must not exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String deliveryState;
    
    @NotBlank(message = "Delivery pincode is required")
    @Size(max = 10, message = "Delivery pincode must not exceed 10 characters")
    @Column(nullable = false, length = 10)
    private String deliveryPincode;
    
    @Size(max = 100, message = "Delivery country must not exceed 100 characters")
    @Column(length = 100)
    @Builder.Default
    private String deliveryCountry = "India";
    
    @Size(max = 15, message = "Contact phone must not exceed 15 characters")
    @Column(length = 15)
    private String contactPhone;
    
    @Size(max = 100, message = "Contact email must not exceed 100 characters")
    @Column(length = 100)
    private String contactEmail;
    
    // Payment details
    @Size(max = 50, message = "Payment method must not exceed 50 characters")
    @Column(length = 50)
    private String paymentMethod;
    
    @Size(max = 100, message = "Payment reference must not exceed 100 characters")
    @Column(length = 100)
    private String paymentReference;
    
    @Column
    private LocalDateTime paymentDate;
    
    // Ratings
    @DecimalMin(value = "1.0", message = "Rating must be at least 1.0")
    @DecimalMax(value = "5.0", message = "Rating cannot exceed 5.0")
    @Digits(integer = 1, fraction = 1, message = "Rating must have maximum 1 integer digit and 1 decimal place")
    @Column(precision = 2, scale = 1)
    private BigDecimal rating;
    
    @Size(max = 500, message = "Review must not exceed 500 characters")
    @Column(length = 500)
    private String review;
    
    @Column
    private LocalDateTime reviewDate;
    
    // Relationships
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<OrderItem> orderItems = new ArrayList<>();
    
    // Enums
    public enum OrderStatus {
        PENDING, CONFIRMED, PROCESSING, PACKED, SHIPPED, 
        OUT_FOR_DELIVERY, DELIVERED, CANCELLED, RETURNED, REFUNDED
    }
    
    public enum PaymentStatus {
        PENDING, PAID, FAILED, REFUNDED, PARTIALLY_REFUNDED
    }
    
    public enum DeliveryType {
        HOME_DELIVERY, PICKUP, EXPRESS_DELIVERY, SCHEDULED_DELIVERY
    }
    
    // Helper methods
    public String getFullDeliveryAddress() {
        StringBuilder address = new StringBuilder();
        address.append(deliveryAddressLine1);
        if (deliveryAddressLine2 != null && !deliveryAddressLine2.trim().isEmpty()) {
            address.append(", ").append(deliveryAddressLine2);
        }
        address.append(", ").append(deliveryCity);
        address.append(", ").append(deliveryState);
        address.append(" - ").append(deliveryPincode);
        if (deliveryCountry != null) {
            address.append(", ").append(deliveryCountry);
        }
        return address.toString();
    }
    
    public Boolean isDelivered() {
        return status == OrderStatus.DELIVERED;
    }
    
    public Boolean isCancelled() {
        return status == OrderStatus.CANCELLED;
    }
    
    public Boolean isPaid() {
        return paymentStatus == PaymentStatus.PAID;
    }
    
    public Boolean canBeCancelled() {
        return status == OrderStatus.PENDING || status == OrderStatus.CONFIRMED;
    }
    
    public Boolean canBeRated() {
        return isDelivered() && rating == null;
    }
    
    public Boolean isRated() {
        return rating != null;
    }
    
    public Integer getTotalItems() {
        return orderItems != null ? orderItems.stream()
                .mapToInt(OrderItem::getQuantity)
                .sum() : 0;
    }
    
    public Integer getUniqueItemsCount() {
        return orderItems != null ? orderItems.size() : 0;
    }
    
    public BigDecimal calculateTotalAmount() {
        return subtotal.add(taxAmount).add(deliveryCharges).subtract(discountAmount);
    }
    
    public void updateTotalAmount() {
        this.totalAmount = calculateTotalAmount();
    }
    
    public void markAsDelivered() {
        this.status = OrderStatus.DELIVERED;
        this.actualDeliveryDate = LocalDateTime.now();
    }
    
    public void markAsCancelled(String reason) {
        this.status = OrderStatus.CANCELLED;
        this.cancellationReason = reason;
        this.cancelledAt = LocalDateTime.now();
    }
    
    public void addRating(BigDecimal rating, String review) {
        this.rating = rating;
        this.review = review;
        this.reviewDate = LocalDateTime.now();
    }
    
    @PrePersist
    protected void onCreate() {
        super.onCreate();
        if (orderDate == null) {
            orderDate = LocalDateTime.now();
        }
        if (orderNumber == null || orderNumber.trim().isEmpty()) {
            orderNumber = generateOrderNumber();
        }
        updateTotalAmount();
    }
    
    @PreUpdate
    protected void onUpdate() {
        super.onUpdate();
        updateTotalAmount();
    }
    
    private String generateOrderNumber() {
        String prefix = "ORD";
        String timestamp = String.valueOf(System.currentTimeMillis());
        return prefix + "-" + timestamp;
    }
}