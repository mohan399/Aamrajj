package Aamraj.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;
    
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
    
    @Size(max = 50, message = "Batch number must not exceed 50 characters")
    @Column(length = 50)
    private String batchNumber;
    
    @Size(max = 200, message = "Special instructions must not exceed 200 characters")
    @Column(length = 200)
    private String specialInstructions;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    @Builder.Default
    private ItemStatus status = ItemStatus.PENDING;
    
    // Product details at time of order (for historical record)
    @Size(max = 100, message = "Product name must not exceed 100 characters")
    @Column(length = 100)
    private String productName;
    
    @Size(max = 50, message = "Product variety must not exceed 50 characters")
    @Column(length = 50)
    private String productVariety;
    
    @Size(max = 100, message = "Product origin must not exceed 100 characters")
    @Column(length = 100)
    private String productOrigin;
    
    @Size(max = 50, message = "Product SKU must not exceed 50 characters")
    @Column(length = 50)
    private String productSku;
    
    @Size(max = 200, message = "Product image URL must not exceed 200 characters")
    @Column(length = 200)
    private String productImageUrl;
    
    // Enums
    public enum ItemStatus {
        PENDING, CONFIRMED, PACKED, SHIPPED, DELIVERED, CANCELLED, RETURNED
    }
    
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
    
    public Boolean isDelivered() {
        return status == ItemStatus.DELIVERED;
    }
    
    public Boolean isCancelled() {
        return status == ItemStatus.CANCELLED;
    }
    
    public Boolean canBeCancelled() {
        return status == ItemStatus.PENDING || status == ItemStatus.CONFIRMED;
    }
    
    public void copyProductDetails(Product product) {
        if (product != null) {
            this.productName = product.getName();
            this.productVariety = product.getVariety();
            this.productOrigin = product.getOrigin();
            this.productSku = product.getSku();
            this.productImageUrl = product.getImageUrl();
        }
    }
    
    @PrePersist
    protected void onCreate() {
        super.onCreate();
        updateTotalPrice();
        if (product != null) {
            copyProductDetails(product);
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        super.onUpdate();
        updateTotalPrice();
    }
}