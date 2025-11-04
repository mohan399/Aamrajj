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
@Table(name = "products")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Product name is required")
    @Size(max = 100, message = "Product name must not exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String name;
    
    @Size(max = 500, message = "Description must not exceed 500 characters")
    @Column(length = 500)
    private String description;
    
    @NotBlank(message = "Product variety is required")
    @Size(max = 50, message = "Variety must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String variety;
    
    @NotBlank(message = "Origin is required")
    @Size(max = 100, message = "Origin must not exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String origin;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Season season;
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Price must have maximum 8 integer digits and 2 decimal places")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @DecimalMin(value = "0.0", message = "Discount percentage must be non-negative")
    @DecimalMax(value = "100.0", message = "Discount percentage cannot exceed 100")
    @Digits(integer = 3, fraction = 2, message = "Discount must have maximum 3 integer digits and 2 decimal places")
    @Column(precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal discountPercentage = BigDecimal.ZERO;
    
    @NotNull(message = "Unit of measurement is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UnitOfMeasurement unitOfMeasurement;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Weight per unit must be greater than 0")
    @Digits(integer = 8, fraction = 3, message = "Weight must have maximum 8 integer digits and 3 decimal places")
    @Column(precision = 11, scale = 3)
    private BigDecimal weightPerUnit;
    
    @Size(max = 20, message = "Weight unit must not exceed 20 characters")
    @Column(length = 20)
    private String weightUnit;
    
    @Min(value = 1, message = "Shelf life must be at least 1 day")
    @Column
    private Integer shelfLifeDays;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private ProductStatus status = ProductStatus.ACTIVE;
    
    @DecimalMin(value = "0.0", message = "Rating must be non-negative")
    @DecimalMax(value = "5.0", message = "Rating cannot exceed 5.0")
    @Digits(integer = 1, fraction = 2, message = "Rating must have maximum 1 integer digit and 2 decimal places")
    @Column(precision = 3, scale = 2)
    @Builder.Default
    private BigDecimal averageRating = BigDecimal.ZERO;
    
    @Min(value = 0, message = "Rating count must be non-negative")
    @Column
    @Builder.Default
    private Integer totalRatings = 0;
    
    @Min(value = 0, message = "Total sales must be non-negative")
    @Column
    @Builder.Default
    private Integer totalSales = 0;
    
    @Size(max = 200, message = "Image URL must not exceed 200 characters")
    @Column(length = 200)
    private String imageUrl;
    
    @Size(max = 100, message = "SKU must not exceed 100 characters")
    @Column(unique = true, length = 100)
    private String sku;
    
    @Size(max = 50, message = "Product code must not exceed 50 characters")
    @Column(unique = true, length = 50)
    private String productCode;
    
    @Size(max = 50, message = "Category must not exceed 50 characters")
    @Column(length = 50)
    private String category;
    
    @Size(max = 100, message = "Subcategory must not exceed 100 characters")
    @Column(length = 100)
    private String subcategory;
    
    @Size(max = 200, message = "Tags must not exceed 200 characters")
    @Column(length = 200)
    private String tags;
    
    @Size(max = 500, message = "Nutritional info must not exceed 500 characters")
    @Column(length = 500)
    private String nutritionalInfo;
    
    @Size(max = 500, message = "Storage instructions must not exceed 500 characters")
    @Column(length = 500)
    private String storageInstructions;
    
    @Column
    private Boolean isOrganic;
    
    @Column
    private Boolean isSeasonal;
    
    @Column
    private Boolean isPremium;
    
    @Column
    private Boolean isExport;
    
    @Size(max = 100, message = "Certification must not exceed 100 characters")
    @Column(length = 100)
    private String certification;
    
    @Column
    private LocalDateTime lastPriceUpdate;
    
    @Column
    private LocalDateTime lastStockUpdate;
    
    // Relationships
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<CartItem> cartItems = new ArrayList<>();
    
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<HubInventory> hubInventories = new ArrayList<>();
    
    // Enums
    public enum Season {
        WINTER, SUMMER, MONSOON, ALL_SEASON
    }
    
    public enum UnitOfMeasurement {
        KG, GRAM, PIECE, BOX, DOZEN, BASKET
    }
    
    public enum ProductStatus {
        ACTIVE, INACTIVE, OUT_OF_STOCK, DISCONTINUED, COMING_SOON
    }
    
    // Helper methods
    public BigDecimal getDiscountedPrice() {
        if (discountPercentage != null && discountPercentage.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal discount = price.multiply(discountPercentage).divide(new BigDecimal("100"));
            return price.subtract(discount);
        }
        return price;
    }
    
    public BigDecimal getDiscountAmount() {
        if (discountPercentage != null && discountPercentage.compareTo(BigDecimal.ZERO) > 0) {
            return price.multiply(discountPercentage).divide(new BigDecimal("100"));
        }
        return BigDecimal.ZERO;
    }
    
    public Boolean hasDiscount() {
        return discountPercentage != null && discountPercentage.compareTo(BigDecimal.ZERO) > 0;
    }
    
    public Boolean isInStock() {
        return status == ProductStatus.ACTIVE;
    }
    
    public Boolean isHighRated() {
        return averageRating != null && averageRating.compareTo(new BigDecimal("4.0")) >= 0;
    }
    
    public void updateRating(BigDecimal newRating) {
        if (totalRatings == 0) {
            averageRating = newRating;
            totalRatings = 1;
        } else {
            BigDecimal totalScore = averageRating.multiply(new BigDecimal(totalRatings));
            totalScore = totalScore.add(newRating);
            totalRatings++;
            averageRating = totalScore.divide(new BigDecimal(totalRatings), 2, java.math.RoundingMode.HALF_UP);
        }
    }
    
    public void incrementSales() {
        this.totalSales++;
    }
    
    @PrePersist
    protected void onCreate() {
        super.onCreate();
        if (productCode == null || productCode.trim().isEmpty()) {
            productCode = generateProductCode();
        }
        if (sku == null || sku.trim().isEmpty()) {
            sku = generateSKU();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        super.onUpdate();
    }
    
    private String generateProductCode() {
        String prefix = "MNG";
        String varietyCode = variety != null ? variety.substring(0, Math.min(3, variety.length())).toUpperCase() : "XXX";
        String timestamp = String.valueOf(System.currentTimeMillis() % 100000);
        return prefix + "-" + varietyCode + "-" + timestamp;
    }
    
    private String generateSKU() {
        String categoryCode = category != null ? category.substring(0, Math.min(2, category.length())).toUpperCase() : "XX";
        String varietyCode = variety != null ? variety.substring(0, Math.min(3, variety.length())).toUpperCase() : "XXX";
        String originCode = origin != null ? origin.substring(0, Math.min(3, origin.length())).toUpperCase() : "XXX";
        String timestamp = String.valueOf(System.currentTimeMillis() % 10000);
        return categoryCode + "-" + varietyCode + "-" + originCode + "-" + timestamp;
    }
}