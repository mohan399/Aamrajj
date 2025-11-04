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

@Entity
@Table(name = "cart_items")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    @Max(value = 999, message = "Quantity cannot exceed 999")
    @Column(nullable = false)
    private Integer quantity;
    
    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Unit price must have maximum 8 integer digits and 2 decimal places")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;
    
    @DecimalMin(value = "0.0", message = "Discount amount must be non-negative")
    @Digits(integer = 8, fraction = 2, message = "Discount amount must have maximum 8 integer digits and 2 decimal places")
    @Column(precision = 10, scale = 2)
    @Builder.Default
    private BigDecimal discountAmount = BigDecimal.ZERO;
    
    @NotNull(message = "Total price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Total price must have maximum 10 integer digits and 2 decimal places")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;
    
    @Size(max = 200, message = "Special instructions must not exceed 200 characters")
    @Column(length = 200)
    private String specialInstructions;
    
    @Column
    private LocalDateTime addedAt;
    
    @Column
    private LocalDateTime lastUpdatedAt;
    
    @Column
    @Builder.Default
    private Boolean isActive = true;
    
    // Helper methods
    public BigDecimal calculateTotalPrice() {
        BigDecimal subtotal = unitPrice.multiply(new BigDecimal(quantity));
        return subtotal.subtract(discountAmount != null ? discountAmount : BigDecimal.ZERO);
    }
    
    public void updateTotalPrice() {
        this.totalPrice = calculateTotalPrice();
    }
    
    public BigDecimal getDiscountPercentage() {
        if (discountAmount != null && discountAmount.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal subtotal = unitPrice.multiply(new BigDecimal(quantity));
            return discountAmount.multiply(new BigDecimal("100")).divide(subtotal, 2, java.math.RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }
    
    public Boolean hasDiscount() {
        return discountAmount != null && discountAmount.compareTo(BigDecimal.ZERO) > 0;
    }
    
    @PrePersist
    protected void onCreate() {
        super.onCreate();
        addedAt = LocalDateTime.now();
        lastUpdatedAt = LocalDateTime.now();
        updateTotalPrice();
    }
    
    @PreUpdate
    protected void onUpdate() {
        super.onUpdate();
        lastUpdatedAt = LocalDateTime.now();
        updateTotalPrice();
    }
}